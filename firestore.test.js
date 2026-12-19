const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_ds_101";
const BOB_UID = "bob_de_202";
const OWNER_UID = "owner_krish_999";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function validProfilePayload(uid, ts) {
  return {
    userId: uid,
    displayName: "Alice Lin",
    track: "DATA_SCIENTIST",
    skillLevel: "INTERMEDIATE",
    dailyMinutes: 45,
    xp: 120,
    streakDays: 3,
    completedTopicIds: ["ds_stats_1"],
    solvedChallengeIds: [],
    bookmarkedResourceIds: [],
    upvotedPostIds: [],
    createdAt: ts,
    updatedAt: ts,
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
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const now = new Date(Date.now() - 2000);
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("app_visits").get());
  await assertFails(
    unauthDb.collection("app_visits").doc("v1").set({
      userId: ALICE_UID,
      displayName: "Anon",
      track: "DATA_SCIENTIST",
      deviceType: "ANDROID_PHONE",
      visitedAt: now,
    })
  );
});

test("Owner Mode app_visits: users log own visit, only verified owner can list all visits, spoofed unverified email denied", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const spoofedOwnerDb = testEnv
    .authenticatedContext("spoof_uid", {
      email: "krishrajshukla@gmail.com",
      email_verified: false,
    })
    .firestore();
  const verifiedOwnerDb = testEnv
    .authenticatedContext(OWNER_UID, {
      email: "krishrajshukla@gmail.com",
      email_verified: true,
    })
    .firestore();

  const ts = new Date(Date.now() - 2000);

  // Alice logs her own visit
  await assertSucceeds(
    aliceDb.collection("app_visits").doc("visit_1").set({
      userId: ALICE_UID,
      displayName: "Alice Lin",
      track: "DATA_SCIENTIST",
      deviceType: "ANDROID_PHONE",
      visitedAt: ts,
    })
  );

  // Regular user cannot list all visits (unfiltered)
  await assertFails(bobDb.collection("app_visits").get());

  // Spoofed owner with email_verified: false cannot list all visits
  await assertFails(spoofedOwnerDb.collection("app_visits").get());

  // Verified owner CAN list all visits in Owner Mode
  await assertSucceeds(verifiedOwnerDb.collection("app_visits").get());

  // Regular user CAN query only their own visits
  await assertSucceeds(
    aliceDb.collection("app_visits").where("userId", "==", ALICE_UID).get()
  );
});

test("Interview reports: owner CRUD and cross-user denial", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const ts = new Date(Date.now() - 2000);

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("interview_reports")
      .doc("rep_1")
      .set({
        userId: ALICE_UID,
        mode: "RECRUITER",
        candidateName: "Rohan Verma",
        sector: "FinTech",
        roleTitle: "Senior Data Scientist",
        overallScore: 86,
        verdict: "CAPABLE",
        summary: "Strong SQL window optimization and clear A/B test power calculations.",
        createdAt: ts,
      })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("interview_reports").get()
  );
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("interview_reports").get()
  );
});

test("Research posts: expanded engineering domains & atomic upvote/comment work", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const ts = new Date(Date.now() - 5000);

  await assertSucceeds(
    aliceDb.collection("research_posts").doc("eng_1").set({
      authorId: ALICE_UID,
      authorName: "Alice Lin",
      visibility: "public",
      title: "Self-Healing Concrete Using Micro-Encapsulated Bacteria",
      summary: "Civil engineering frontier to extend bridge lifespans by 3x and cut cement CO2 emissions.",
      domain: "CIVIL_MECHANICAL",
      status: "ACTIVE_RESEARCH",
      upvoteCount: 0,
      commentCount: 0,
      createdAt: ts,
      updatedAt: ts,
    })
  );

  await assertSucceeds(
    bobDb.collection("research_posts").where("visibility", "==", "public").get()
  );
  await assertFails(bobDb.collection("research_posts").get());

  const batch = bobDb.batch();
  const voteTs = new Date(Date.now() - 1000);
  batch.set(
    bobDb.collection("research_posts").doc("eng_1").collection("upvotes").doc(BOB_UID),
    { userId: BOB_UID, postId: "eng_1", createdAt: voteTs }
  );
  batch.update(bobDb.collection("research_posts").doc("eng_1"), {
    upvoteCount: 1,
    updatedAt: voteTs,
  });
  await assertSucceeds(batch.commit());
});

test("User profile: owner create & cross-user denial still enforced", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const ts = new Date(Date.now() - 3000);
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set(validProfilePayload(ALICE_UID, ts))
  );
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
});

test("User activities tree & system_config: verified owner only for global list and scale config writes", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const verifiedOwnerDb = testEnv
    .authenticatedContext(OWNER_UID, {
      email: "krishrajshukla@gmail.com",
      email_verified: true,
    })
    .firestore();
  const ts = new Date(Date.now() - 2000);

  // Alice logs her own activity
  await assertSucceeds(
    aliceDb.collection("user_activities").doc("act_1").set({
      userId: ALICE_UID,
      displayName: "Alice Lin",
      section: "DRILLS",
      actionDetail: "Opened LeetCode Two Sum",
      deviceType: "ANDROID_PHONE",
      createdAt: ts,
    })
  );

  // Bob cannot list all activities
  await assertFails(bobDb.collection("user_activities").get());

  // Verified owner CAN list all activities
  await assertSucceeds(verifiedOwnerDb.collection("user_activities").get());

  // Regular user CANNOT write system_config
  await assertFails(
    aliceDb.collection("system_config").doc("scale_profile").set({
      maxConcurrentUsersTarget: 5000,
      autoRefreshMinutes: 5,
      queryPageSize: 100,
      botProtectionEnabled: true,
      offlineCacheEnabled: true,
      updatedBy: ALICE_UID,
      updatedAt: ts,
    })
  );

  // Verified owner CAN write system_config and signed-in users can read it
  await assertSucceeds(
    verifiedOwnerDb.collection("system_config").doc("scale_profile").set({
      maxConcurrentUsersTarget: 5000,
      autoRefreshMinutes: 5,
      queryPageSize: 100,
      botProtectionEnabled: true,
      offlineCacheEnabled: true,
      updatedBy: OWNER_UID,
      updatedAt: ts,
    })
  );
  await assertSucceeds(
    aliceDb.collection("system_config").doc("scale_profile").get()
  );
});


test("Reviews: ek user ek review, pending se shuru, owner approve kare tabhi public", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const spoofedOwnerDb = testEnv
    .authenticatedContext("spoof_uid", {
      email: "krishrajshukla@gmail.com",
      email_verified: false,
    })
    .firestore();
  const verifiedOwnerDb = testEnv
    .authenticatedContext(OWNER_UID, {
      email: "krishrajshukla@gmail.com",
      email_verified: true,
    })
    .firestore();
  const ts = new Date(Date.now() - 2000);
  const aliceReview = {
    userId: ALICE_UID,
    userName: "Alice Lin",
    rating: 5,
    text: "Wanda aur roadmap bahut kaam ke hain.",
    status: "pending",
    createdAt: ts,
  };

  // Bina login review nahi ja sakta, aur doosre ke naam par bhi nahi
  await assertFails(unauthDb.collection("reviews").doc(ALICE_UID).set(aliceReview));
  await assertFails(bobDb.collection("reviews").doc(ALICE_UID).set(aliceReview));

  // Seedha approved bana kar nakli review nahi ghus sakta
  await assertFails(
    aliceDb.collection("reviews").doc(ALICE_UID).set({ ...aliceReview, status: "approved" })
  );
  // Rating seema ke bahar nahi
  await assertFails(
    aliceDb.collection("reviews").doc(ALICE_UID).set({ ...aliceReview, rating: 6 })
  );
  await assertFails(
    aliceDb.collection("reviews").doc(ALICE_UID).set({ ...aliceReview, rating: 0 })
  );

  // Apna pending review ja sakta hai (doc id = userId, ek hi review)
  await assertSucceeds(aliceDb.collection("reviews").doc(ALICE_UID).set(aliceReview));
  // Doosra review/update apne aap approve nahi kar sakta
  await assertFails(
    aliceDb.collection("reviews").doc(ALICE_UID).update({ status: "approved", reviewedAt: ts })
  );

  // Pending review public ko nahi dikhta; apne user aur owner ko dikhta hai
  await assertFails(unauthDb.collection("reviews").doc(ALICE_UID).get());
  await assertFails(bobDb.collection("reviews").doc(ALICE_UID).get());
  await assertSucceeds(aliceDb.collection("reviews").doc(ALICE_UID).get());
  await assertSucceeds(verifiedOwnerDb.collection("reviews").get());
  await assertFails(bobDb.collection("reviews").get());

  // Nakli (unverified) owner approve nahi kar sakta; verified owner kar sakta hai,
  // lekin review ka text/rating owner bhi nahi badal sakta
  await assertFails(
    spoofedOwnerDb.collection("reviews").doc(ALICE_UID).update({ status: "approved", reviewedAt: ts })
  );
  await assertFails(
    verifiedOwnerDb.collection("reviews").doc(ALICE_UID).update({ text: "badla hua", reviewedAt: ts })
  );
  await assertSucceeds(
    verifiedOwnerDb.collection("reviews").doc(ALICE_UID).update({ status: "approved", reviewedAt: ts })
  );

  // Approve ke baad sabko dikhta hai, bina login bhi
  await assertSucceeds(unauthDb.collection("reviews").doc(ALICE_UID).get());
  await assertSucceeds(
    unauthDb.collection("reviews").where("status", "==", "approved").get()
  );

  // Doosra user review hata nahi sakta; apna user hata sakta hai
  await assertFails(bobDb.collection("reviews").doc(ALICE_UID).delete());
  await assertSucceeds(aliceDb.collection("reviews").doc(ALICE_UID).delete());
});
