const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_learner_01";
const BOB_UID = "bob_learner_02";
const ADMIN_UID = "admin_root_01";
const ADMIN_EMAIL = "atharvarane606@gmail.com";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function validUserAccount(uid, overrides = {}) {
  const now = new Date(Date.now() - 2000);
  return {
    userId: uid,
    email: `${uid}@example.com`,
    displayName: `Learner ${uid}`,
    role: "LEARNER",
    banned: false,
    energy: 5,
    maxEnergy: 5,
    unlimitedEnergy: false,
    streakDays: 0,
    longestStreak: 0,
    totalXp: 0,
    activeCourseId: "german",
    completedLessonIds: [],
    knownWordsGerman: ["Hallo", "Danke"],
    knownWordsFrench: ["Bonjour", "Merci"],
    claimedMilestones: [],
    featureAiTutor: true,
    featureSpeaking: true,
    featureListening: true,
    featureGames: true,
    featureSocial: true,
    featureLeaderboard: true,
    featureTranslator: true,
    remindersEnabled: true,
    reminderHour: 19,
    lastActiveDate: "2026-12-06",
    createdAt: now,
    updatedAt: now,
    ...overrides,
  };
}

function validPublicProfile(uid, overrides = {}) {
  const now = new Date(Date.now() - 2000);
  return {
    userId: uid,
    displayName: `Learner ${uid}`,
    activeCourseId: "german",
    cefrLevel: "A1",
    totalXp: 120,
    streakDays: 3,
    discoverable: true,
    banned: false,
    createdAt: now,
    updatedAt: now,
    ...overrides,
  };
}

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated users cannot read or write any collection", async () => {
  const db = testEnv.unauthenticatedContext().firestore();
  await assertFails(db.collection("users").doc(ALICE_UID).get());
  await assertFails(db.collection("public_profiles").where("discoverable", "==", true).where("banned", "==", false).get());
  await assertFails(db.collection("friend_requests").where("participantUids", "array-contains", ALICE_UID).get());
  await assertFails(db.collection("course_announcements").where("published", "==", true).get());
  await assertFails(db.collection("users").doc(ALICE_UID).set(validUserAccount(ALICE_UID)));
});

test("Learner creates own account, updates progress, cannot escalate privileges or read other PII", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID, { email: "alice@example.com", email_verified: true }).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID, { email: "bob@example.com", email_verified: true }).firestore();

  // Valid self-registration
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).set(validUserAccount(ALICE_UID)));

  // Reject self-assigned ADMIN role or unlimitedEnergy
  await assertFails(bobDb.collection("users").doc(BOB_UID).set(validUserAccount(BOB_UID, { role: "ADMIN", unlimitedEnergy: true })));

  // Reject shadow ghost field on create
  await assertFails(bobDb.collection("users").doc(BOB_UID).set(validUserAccount(BOB_UID, { isVerified: true })));

  // Reject cross-user PII read
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());

  // Valid progress update by owner
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).update({
    totalXp: 250,
    streakDays: 2,
    longestStreak: 2,
    energy: 4,
    knownWordsGerman: ["Hallo", "Danke", "Bitte", "Wasser"],
    updatedAt: new Date(Date.now() - 1000),
  }));

  // Reject owner trying to re-enable feature flag or grant unlimitedEnergy or change role
  await assertFails(aliceDb.collection("users").doc(ALICE_UID).update({
    unlimitedEnergy: true,
    updatedAt: new Date(Date.now() - 500),
  }));
  await assertFails(aliceDb.collection("users").doc(ALICE_UID).update({
    role: "ADMIN",
    updatedAt: new Date(Date.now() - 500),
  }));
  await assertFails(aliceDb.collection("users").doc(ALICE_UID).update({
    featureAiTutor: false,
    updatedAt: new Date(Date.now() - 500),
  }));
});

test("Bootstrap admin with verified email has full management & unlimited energy; unverified spoof fails", async () => {
  const spoofAdminDb = testEnv.authenticatedContext("spoof_1", { email: ADMIN_EMAIL, email_verified: false }).firestore();
  const realAdminDb = testEnv.authenticatedContext(ADMIN_UID, { email: ADMIN_EMAIL, email_verified: true }).firestore();
  const aliceDb = testEnv.authenticatedContext(ALICE_UID, { email: "alice@example.com", email_verified: true }).firestore();

  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).set(validUserAccount(ALICE_UID)));

  // Spoofed unverified admin email is rejected
  await assertFails(spoofAdminDb.collection("users").get());
  await assertFails(spoofAdminDb.collection("users").doc(ALICE_UID).update({ banned: true, updatedAt: new Date(Date.now() - 500) }));

  // Real bootstrap admin can create admin profile with unlimited energy, list users, toggle feature flags, and ban
  await assertSucceeds(realAdminDb.collection("users").doc(ADMIN_UID).set(
    validUserAccount(ADMIN_UID, { email: ADMIN_EMAIL, role: "ADMIN", unlimitedEnergy: true, energy: 999 })
  ));
  await assertSucceeds(realAdminDb.collection("users").get());
  await assertSucceeds(realAdminDb.collection("users").doc(ALICE_UID).update({
    featureAiTutor: false,
    banned: true,
    banReason: "Spamming leaderboard",
    updatedAt: new Date(Date.now() - 500),
  }));

  // Once banned, Alice can still read her own profile (to display ban screen) but cannot mutate progress
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).get());
  await assertFails(aliceDb.collection("users").doc(ALICE_UID).update({
    totalXp: 9999,
    updatedAt: new Date(Date.now() - 200),
  }));
});

test("Course enrollments subcollection isolated per owner and accessible to admin", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = new Date(Date.now() - 2000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("enrollments").doc("german").set({
      courseId: "german",
      currentCefr: "A1",
      targetCefr: "B1",
      examDateMillis: Date.now() + 86400000 * 30,
      dailyGoalXp: 100,
      lessonsCompleted: 2,
      totalLessons: 12,
      accuracyPercent: 92,
      active: true,
      createdAt: now,
      updatedAt: now,
    })
  );

  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("enrollments").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("enrollments").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("enrollments").doc("german").get());
});

test("Public profiles leaderboard query alignment & friend requests lifecycle", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();

  await assertSucceeds(aliceDb.collection("public_profiles").doc(ALICE_UID).set(validPublicProfile(ALICE_UID)));
  await assertSucceeds(bobDb.collection("public_profiles").doc(BOB_UID).set(validPublicProfile(BOB_UID)));

  // Aligned leaderboard query succeeds; unfiltered query fails for regular learner
  await assertSucceeds(
    aliceDb.collection("public_profiles")
      .where("discoverable", "==", true)
      .where("banned", "==", false)
      .get()
  );
  await assertFails(aliceDb.collection("public_profiles").get());

  // Friend request create (Alice -> Bob)
  const reqId = `${ALICE_UID}_${BOB_UID}`;
  const now = new Date(Date.now() - 1000);
  await assertSucceeds(aliceDb.collection("friend_requests").doc(reqId).set({
    fromUserId: ALICE_UID,
    fromDisplayName: "Alice",
    toUserId: BOB_UID,
    toDisplayName: "Bob",
    participantUids: [ALICE_UID, BOB_UID],
    status: "PENDING",
    createdAt: now,
    updatedAt: now,
  }));

  // Participant query succeeds; unfiltered list fails
  await assertSucceeds(bobDb.collection("friend_requests").where("participantUids", "array-contains", BOB_UID).get());
  await assertFails(bobDb.collection("friend_requests").get());

  // Sender cannot accept their own request; recipient can accept
  await assertFails(aliceDb.collection("friend_requests").doc(reqId).update({
    status: "ACCEPTED",
    updatedAt: new Date(Date.now() - 500),
  }));
  await assertSucceeds(bobDb.collection("friend_requests").doc(reqId).update({
    status: "ACCEPTED",
    updatedAt: new Date(Date.now() - 500),
  }));

  // Terminal state locking: once ACCEPTED, recipient cannot flip to DECLINED
  await assertFails(bobDb.collection("friend_requests").doc(reqId).update({
    status: "DECLINED",
    updatedAt: new Date(Date.now() - 200),
  }));
});

test("Course announcements are admin-write only and learner-readable when published", async () => {
  const adminDb = testEnv.authenticatedContext(ADMIN_UID, { email: ADMIN_EMAIL, email_verified: true }).firestore();
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const now = new Date(Date.now() - 1000);

  // Regular learner cannot publish announcement
  await assertFails(aliceDb.collection("course_announcements").doc("ann_1").set({
    courseId: "german",
    title: "Fake update",
    message: "Should fail",
    category: "COURSE_UPDATE",
    published: true,
    createdBy: ALICE_UID,
    createdAt: now,
    updatedAt: now,
  }));

  // Admin publishes announcement
  await assertSucceeds(adminDb.collection("course_announcements").doc("ann_1").set({
    courseId: "german",
    title: "Goethe B1 Mock Exam Ready",
    message: "New fast-track B1 reading & speaking modules are live!",
    category: "COURSE_UPDATE",
    published: true,
    createdBy: ADMIN_UID,
    createdAt: now,
    updatedAt: now,
  }));

  // Learner reads published announcements with aligned filter
  await assertSucceeds(aliceDb.collection("course_announcements").where("published", "==", true).get());
});
