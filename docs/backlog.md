# Backlog

## Task Tracking Options

For this project, there are three practical ways to track work:

1. Keep the backlog in the repository.
   Best for early design and POC work. Fastest option, easy to version with the codebase, and good enough until delivery cadence and team size grow.

2. Use GitHub Issues and Milestones.
   Best when you want assignable tasks, comments, labels, and a simple workflow without introducing another tool.

3. Use a dedicated tracker such as Jira, Azure Boards, or Linear.
   Best when you need sprint planning, estimation, dependencies, reporting, and larger team coordination.

## Recommended Approach

For the current stage, use a repository-based backlog first, then promote items into GitHub Issues once implementation starts.

Why this fits now:

1. The scope is still being shaped.
2. The POC needs fast iteration more than process.
3. The backlog should stay close to architecture and API decisions.

Working rules are defined in [docs/work-protocol.md](docs/work-protocol.md).
Code style rules belong in [docs/code-style.md](docs/code-style.md).
Major task completion evidence belongs in [docs/task-log.md](docs/task-log.md).

## Backlog Format

Status values:

- `todo`
- `in-progress`
- `done`
- `blocked`

Priority values:

- `P0` critical for POC
- `P1` important next
- `P2` later

## Epics

### E1. Foundation

Goal: establish backend and frontend project skeletons and local development workflow.

| ID | Task | Priority | Status |
| --- | --- | --- | --- |
| E1-T1 | Create Spring Boot server project structure | P0 | done |
| E1-T2 | Create Vue SPA project structure with Vuex and router | P0 | done |
| E1-T3 | Define local development setup and ports | P0 | done |
| E1-T4 | Add base README run instructions | P1 | done |

### E2. Authentication

Goal: provide basic registration, login, and protected backend/frontend flows.

POC note: use lightweight JSON file storage for user persistence instead of a relational database.

| ID | Task | Priority | Status |
| --- | --- | --- | --- |
| E2-T1 | Define user entity and persistence model | P0 | done |
| E2-T2 | Implement register API | P0 | done |
| E2-T3 | Implement login API | P0 | done |
| E2-T4 | Add password hashing and auth security config | P0 | done |
| E2-T5 | Add Vuex auth store and route guards | P0 | done |

### E3. Broker Abstraction

Goal: isolate broker-specific logic behind a backend integration layer.

| ID | Task | Priority | Status |
| --- | --- | --- | --- |
| E3-T1 | Define broker client interface | P0 | todo |
| E3-T2 | Define normalized position DTOs | P0 | todo |
| E3-T3 | Define broker error handling model | P1 | todo |

### E4. IBKR Integration

Goal: connect the backend to Interactive Brokers and fetch positions.

| ID | Task | Priority | Status |
| --- | --- | --- | --- |
| E4-T1 | Evaluate and add IBKR Java client dependency | P0 | todo |
| E4-T2 | Implement hardcoded IBKR config provider for POC | P0 | todo |
| E4-T3 | Build IBKR positions service | P0 | todo |
| E4-T4 | Map IBKR response to internal DTOs | P0 | todo |
| E4-T5 | Handle connection and timeout errors | P1 | todo |

### E5. Portfolio API

Goal: expose authenticated REST endpoints for portfolio positions.

| ID | Task | Priority | Status |
| --- | --- | --- | --- |
| E5-T1 | Implement GET /positions/account/{accountId} | P0 | todo |
| E5-T2 | Protect positions endpoint with authentication | P0 | todo |
| E5-T3 | Add API error responses and validation | P1 | todo |
| E5-T4 | Add integration test for positions endpoint | P1 | todo |

### E6. SPA Shell

Goal: establish navigation, app layout, and route structure.

| ID | Task | Priority | Status |
| --- | --- | --- | --- |
| E6-T1 | Add routes for register, login, main, portfolio, position, settings | P0 | todo |
| E6-T2 | Create base layout and navigation shell | P0 | todo |
| E6-T3 | Add frontend API client layer | P0 | todo |

### E7. Positions UI

Goal: display portfolio positions in the SPA.

| ID | Task | Priority | Status |
| --- | --- | --- | --- |
| E7-T1 | Create Vuex positions module | P0 | todo |
| E7-T2 | Create portfolio view | P0 | todo |
| E7-T3 | Create positions view | P0 | todo |
| E7-T4 | Render positions table with loading and error states | P0 | todo |

### E8. User Settings

Goal: allow users to define IBKR connection settings for the non-POC phase.

| ID | Task | Priority | Status |
| --- | --- | --- | --- |
| E8-T1 | Create user settings backend model and API | P2 | todo |
| E8-T2 | Create settings UI for IBKR connection config | P2 | todo |
| E8-T3 | Securely store broker configuration values | P2 | todo |

## POC Scope

Target POC outcome:

1. User can log in.
2. Backend connects to IBKR using hardcoded configuration.
3. Backend exposes `GET /positions/account/{accountId}`.
4. SPA displays positions for the configured account.

POC tasks are:

- `E1-T1`
- `E1-T2`
- `E1-T3`
- `E2-T1`
- `E2-T2`
- `E2-T3`
- `E2-T4`
- `E2-T5`
- `E3-T1`
- `E3-T2`
- `E4-T1`
- `E4-T2`
- `E4-T3`
- `E4-T4`
- `E5-T1`
- `E5-T2`
- `E6-T1`
- `E6-T2`
- `E6-T3`
- `E7-T1`
- `E7-T2`
- `E7-T3`
- `E7-T4`

## Suggested Next Tracking Step

If you want stronger workflow control, convert each `P0` task into a GitHub Issue and apply labels such as:

- `epic:foundation`
- `epic:auth`
- `epic:ibkr`
- `epic:portfolio-api`
- `epic:ui`
- `priority:p0`
- `status:todo`