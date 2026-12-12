# Brevo Mobile RP

Android client with two selectable servers:

- **Brevo**: `188.127.241.74:2924`
- **BBJ**: `188.127.241.74:3568`

The selected server is persisted to `SAMP/settings.ini` before connecting.

## Release build

Set `ANDROID_KEYSTORE_FILE`, `ANDROID_KEYSTORE_PASSWORD`, `ANDROID_KEY_ALIAS`,
and `ANDROID_KEY_PASSWORD`, then run:

```bash
./gradlew assembleRelease
```