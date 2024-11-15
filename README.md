# Hotel self check-in (audit trail)

Logs every decision for the guests to an append-only file, with no images, and can purge by age.

## Decisions

**Everything runs on the device.** Guests confirm they are the person on the booking at a lobby tablet before a key is issued. A phone at the lobby tablet should keep working when the network does not, and biometric images should not travel for a simple check.

**Liveness before the match.** A spoof should never get a similarity score to argue about.

**One thing per project.** `AuditLog` appends one JSON line per decision (time, person id, similarity, liveness, outcome) to the app's private storage, rotates the file by size, and offers `purgeOlderThan(days)`. Images are never written; the log stores numbers and ids only.

**Thresholds live in one file.** `Policy.kt`, because the right numbers depend on your cameras: 0.80 for matching and 0.55 for liveness are where I started.

**Guests are often tired and in travel clothes with phones in hand; give them a retry before you send them to the desk.**

## Setup

1. Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`.
2. You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`.
3. Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
4. Use a physical device; liveness needs a real camera.
5. Identify a few photos, then watch the history fill. *Purge* removes old entries.

## Credit and related

FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.

When you outgrow a single on-device check, [idv-agent](https://github.com/faceonlive/idv-agent) is the FaceOnLive reference for the complete identity-verification flow.
