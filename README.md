# sk-ta-java

sk-ta-java: generated from the skeletons catalog

Generated from the `ta-java` template of the skeletons catalog: the same scenarios as `ta-playwright-py` and
`ta-robot`, in Java.

> Generated in the catalog's generation pass (2026-11-28) and **not yet verified** by the catalog harness.

```bash
make setup browsers
make e2e                    # local profile (http://127.0.0.1:14100: start py-fastapi first)
make e2e PROFILE=prod       # @Tag("prod-safe") tests only
make ci                     # lint + the framework's own tests; scenarios compile but do not run
```

| Part | Where |
|---|---|
| Profiles | `src/test/resources/profiles/<profile>.properties` → `TargetProfile` |
| API client (REST Assured) | `api/NotesApiClient` |
| Page objects (Playwright, by data-testid) | `pages/NotesPage` |
| Scenarios (`*E2E`, Failsafe) | `tests/NotesUiE2E`, `tests/NotesApiE2E` |
| Reports | Allure (`make report`) |
