# Work Protocol

## Purpose

This document defines how work is planned, implemented, reviewed, tested, and recorded for the `utrade` project.

The main goals are:

1. Keep delivery predictable.
2. Make code quality expectations explicit.
3. Ensure every major task has test coverage or a documented testing outcome.
4. Preserve a clear record of how each major task was verified.

## Working Principles

1. Deliver in small, reviewable increments.
2. Prefer vertical slices over broad unfinished scaffolding.
3. Complete work only when code, tests, and documentation are aligned.
4. Record verification evidence for every major task.
5. Do not mark a major task as done without a test result entry.

## Source Documents

The following project documents are the working baseline:

1. [docs/backlog.md](docs/backlog.md) for epics and tasks.
2. [docs/work-protocol.md](docs/work-protocol.md) for delivery rules.
3. `README.md` for project overview and run instructions.

## Task Levels

### Major Task

A major task is any task that changes one or more of the following:

1. Public API behavior.
2. Authentication or authorization behavior.
3. Persistence model or database schema.
4. Broker integration logic.
5. UI behavior visible to users.
6. Cross-cutting application configuration.

Major tasks require:

1. Implementation.
2. Test execution.
3. Recorded test evidence.
4. Update to backlog status.

### Minor Task

A minor task is a low-risk change such as:

1. Refactoring with no behavior change.
2. Documentation-only changes.
3. Naming cleanup.
4. Logging improvements.

Minor tasks should still be validated, but do not require the full major-task evidence record unless requested.

## Task Lifecycle

Every task should move through the following states:

1. `todo`
2. `in-progress`
3. `blocked`
4. `done`

### Entry Criteria for `in-progress`

Before starting a task:

1. The task exists in [docs/backlog.md](docs/backlog.md).
2. Scope is clear enough to implement.
3. Dependencies are identified.
4. Acceptance intent is understood.

### Exit Criteria for `done`

A task can be marked `done` only when:

1. The implementation is complete.
2. Relevant tests were added or existing tests were executed.
3. Test outcomes were recorded.
4. Documentation was updated if behavior or setup changed.
5. Known limitations or follow-ups were captured.

## Definition of Done

For a major task, done means all of the following are true:

1. The task objective is implemented.
2. The code builds successfully for the affected area, when build tooling exists.
3. Automated tests were added or updated where practical.
4. Manual verification was performed where automated verification is insufficient.
5. A test record was added to the task record.
6. Any remaining gaps are explicitly documented.

If a task cannot be fully tested, it must not be silently marked complete. The limitation must be recorded.

## Code Style Ownership

The project owner can define and evolve code style rules.

Until a dedicated code style document exists, use these defaults:

1. Prefer clear, explicit naming over short names.
2. Keep methods and components focused.
3. Avoid unnecessary abstractions early in the project.
4. Keep backend APIs consistent in naming and error structure.
5. Keep frontend state shape explicit and predictable.
6. Add comments only where logic is not self-evident.

## Code Style Change Protocol

When you want to define or update code style, add or update a dedicated document such as `docs/code-style.md`.

Recommended sections for that document:

1. Java conventions.
2. Spring Boot conventions.
3. Vue conventions.
4. Vuex store conventions.
5. API naming conventions.
6. Testing conventions.
7. File and folder naming rules.

Once that document exists, implementation work should follow it.

## Testing Protocol

Testing is mandatory for each major task.

### Required Testing Rule

On completion of each major task:

1. Run relevant automated tests where available.
2. Perform manual verification when needed.
3. Record exactly how the task was tested.
4. Record the result as pass, fail, or partially verified.

### Acceptable Test Types

Use one or more of the following as appropriate:

1. Unit tests.
2. Integration tests.
3. API tests.
4. UI component tests.
5. End-to-end manual verification.
6. Smoke tests.

### Testing Expectations by Change Type

Backend API task:

1. Unit or integration coverage for service/controller logic.
2. Manual API verification if external integration is involved.

Frontend UI task:

1. Component or store verification where practical.
2. Manual UI validation for routing, rendering, and user flow.

External broker integration task:

1. Mocked automated tests where possible.
2. Manual integration verification against the target environment when available.
3. Clear note if live broker testing was not possible.

Configuration or infrastructure task:

1. Startup/build verification.
2. Smoke validation of the changed path.

## Test Record Requirement

Each major task must include a test record.

The record can live in one of these places:

1. Under the task entry in [docs/backlog.md](docs/backlog.md).
2. In a dedicated execution log document such as `docs/task-log.md`.

Recommended approach:

1. Keep task status in [docs/backlog.md](docs/backlog.md).
2. Keep test evidence in `docs/task-log.md` once the project starts implementation.

## Test Record Template

Use this template for each major task:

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

## Failure and Partial Verification Protocol

If testing fails or cannot be completed:

1. Do not mark the task as fully done.
2. Set status to `blocked` or keep it `in-progress`.
3. Record what was attempted.
4. Record why verification is incomplete.
5. Record what remains to be tested.

If implementation is merged despite partial verification, the task record must clearly say `partial`.

## Review Checklist for Major Tasks

Before closing a major task, confirm:

1. The task matches backlog scope.
2. The implementation is complete enough to use.
3. Tests were executed.
4. Testing evidence was written down.
5. Documentation was updated where needed.
6. Follow-up work was added back to the backlog if discovered.

## Recommended Next Documents

To make this process operational, add these documents next:

1. `docs/code-style.md` for project coding conventions.
2. `docs/task-log.md` for completed-task test records.
3. `docs/architecture.md` for technical decisions.

## Initial Team Rule

Until the project defines a more detailed workflow, use this rule:

No major task is complete unless it includes both:

1. A test.
2. A written record of how that test was performed and what the result was.