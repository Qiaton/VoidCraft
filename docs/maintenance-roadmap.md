# Maintenance Notes

Non-urgent cleanup ideas live here so they do not get mixed into gameplay fixes.

## Possible Cleanup

- Keep `com.example.voidcraft` until a dedicated package rename is planned.
- Split very large module or rendering classes only when the change has a clear benefit.
- Keep networking changes small and review payload ids when adding packets.
- Keep shader changes separate from gameplay behavior.

Use this helper when planning refactors:

```bash
./gradlew reportSourceHotspots
```
