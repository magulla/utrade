# Task Log

## Purpose

This document records completion evidence for major tasks.

Rules:

1. Add one entry per completed major task.
2. Record both automated and manual testing where applicable.
3. If testing is partial, say so explicitly.
4. Keep entries concise but specific.

## Entry Template

```md
## Task: <TASK-ID> <TASK NAME>

- Status: done
- Date:
- Owner:

### Summary

Short description of what was implemented.

### Automated Testing

- Commands run:
- Test scope:
- Result: pass | fail | partial

### Manual Testing

- Steps performed:
- Environment:
- Result: pass | fail | partial

### Evidence

- Key output summary:
- Screens checked or endpoints exercised:

### Known Gaps

- Any untested or partially tested areas.
```

## Task: E1-T1 E1-T4 Foundation Scaffolding and Local Development Setup

- Status: done
- Date: 2026-03-26
- Owner: GitHub Copilot

### Summary

Created the Spring Boot backend scaffold with Gradle, created the Vue SPA scaffold, added Vue Router and Vuex, replaced starter demo content with application views, defined local development ports, configured the frontend API proxy, and added local run instructions.

### Automated Testing

- Commands run:
	- `cd server && ./gradlew test`
	- `cd ui && npm run build`
- Test scope:
	- Backend Spring Boot scaffold loads and test suite passes.
	- Frontend Vue application compiles with router and Vuex configured.
- Result: pass

### Manual Testing

- Steps performed:
	- Verified generated backend and frontend project structures.
	- Verified local configuration choices for backend port `8080` and frontend port `5173`.
	- Verified Vite proxy configuration targets backend `/api` requests to `http://localhost:8080`.
- Environment:
	- Dev container on Ubuntu 24.04.3 LTS
	- Java 25 runtime with Gradle wrapper using Spring Boot project toolchain `21`
	- Node.js `24.11.1`
- Result: pass

### Evidence

- Key output summary:
	- Gradle test run completed successfully.
	- Vite production build completed successfully.
- Screens checked or endpoints exercised:
	- No browser-based UI execution yet.
	- No backend API endpoints beyond scaffold startup test yet.

### Known Gaps

- Authentication is not implemented yet.
- API client layer is still only a base placeholder.
- No live browser run was performed in this step.

## Task: E2-T1 E2-T4 Authentication Backend with JSON User Store

- Status: done
- Date: 2026-03-26
- Owner: GitHub Copilot

### Summary

Implemented a lightweight JSON-backed authentication backend for the POC. Added a file-based user store, registration and login APIs, password hashing with BCrypt, minimal Spring Security configuration, validation, and error responses.

### Automated Testing

- Commands run:
	- `cd server && ./gradlew test`
- Test scope:
	- Registration API creates users in the JSON-backed store.
	- Login API rejects invalid credentials.
	- Login API returns a token payload for valid credentials.
- Result: pass

### Manual Testing

- Steps performed:
	- Reviewed generated JSON storage path configuration in application properties.
	- Reviewed security rules to confirm `/api/auth/**` is open and other routes remain protected.
	- Reviewed the auth controller request and response contract for register and login.
- Environment:
	- Dev container on Ubuntu 24.04.3 LTS
	- Java 25 runtime with Gradle wrapper using Spring Boot project toolchain `21`
- Result: pass

### Evidence

- Key output summary:
	- Backend Gradle test run completed successfully after adding auth components and tests.
- Screens checked or endpoints exercised:
	- Automated MockMvc tests exercised `/api/auth/register` and `/api/auth/login`.

### Known Gaps

- Tokens are placeholder Base64-encoded session values, not JWTs yet.
- Frontend auth flow and route guards are not implemented yet.
- Protected API access beyond auth endpoints is not yet wired to token validation.

## Task: E2-T5 Frontend Auth Store and Route Guards

- Status: done
- Date: 2026-03-26
- Owner: GitHub Copilot

### Summary

Implemented the Vuex authentication module, auth API client, login and register forms, local auth persistence in browser storage, and router guards that protect authenticated application routes.

### Automated Testing

- Commands run:
	- `cd ui && npm run build`
- Test scope:
	- Vue application compiles with the auth store, router guards, and auth views.
	- Build validates the new modules and route integration.
- Result: pass

### Manual Testing

- Steps performed:
	- Reviewed route metadata and guard behavior for authenticated and guest-only screens.
	- Reviewed auth state persistence and logout behavior in the Vuex module.
	- Reviewed login and register forms for required fields and backend integration wiring.
- Environment:
	- Dev container on Ubuntu 24.04.3 LTS
	- Node.js `24.11.1`
- Result: pass

### Evidence

- Key output summary:
	- Frontend production build completed successfully after auth flow integration.
- Screens checked or endpoints exercised:
	- Build-time validation only.
	- No browser-driven end-to-end run was performed in this step.

### Known Gaps

- Frontend token usage is local-state only; authenticated API request headers are not yet implemented.
- No browser-based manual validation has been executed yet.
- Backend still uses placeholder token generation rather than JWT validation.

## Task: E2 Storage Refactor to Generic JSON Store and Repository Layer

- Status: done
- Date: 2026-03-26
- Owner: GitHub Copilot

### Summary

Refactored auth-specific file storage into a shared generic JSON file store and introduced a domain repository layer for users. Auth services now depend on a repository abstraction rather than direct file-store semantics.

### Automated Testing

- Commands run:
	- `cd server && ./gradlew test`
- Test scope:
	- Existing auth controller tests validate registration and login behavior after the storage refactor.
	- Test isolation validates repeated runs against the JSON-backed test file.
- Result: pass

### Manual Testing

- Steps performed:
	- Reviewed package boundaries to confirm storage and repository responsibilities are separated.
	- Verified auth service now depends on `UserRepository` rather than a storage-specific interface.
	- Verified generic JSON storage can be reused by additional domain repositories.
- Environment:
	- Dev container on Ubuntu 24.04.3 LTS
	- Java 25 runtime with Gradle wrapper using Spring Boot project toolchain `21`
- Result: pass

### Evidence

- Key output summary:
	- Backend Gradle test run completed successfully after repository and storage refactor.
- Screens checked or endpoints exercised:
	- Automated MockMvc tests exercised `/api/auth/register` and `/api/auth/login` after the refactor.

### Known Gaps

- Only the user domain currently uses the generic storage layer.
- Update semantics for repositories beyond append-style writes are not implemented yet.