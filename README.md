# utrade

Trading application wrapper over existing brokers, starting with IBKR.

Project planning and task tracking live in [docs/backlog.md](docs/backlog.md).

## Local Development

### Backend

```bash
cd server
./gradlew bootRun
```

Backend defaults:

1. Port `8080`
2. JSON-backed user storage at `server/data/users.json`
3. Actuator health endpoint enabled

Persistence approach for the POC:

1. Generic JSON file storage in the shared storage layer.
2. Domain repositories use that storage for read and write operations.
3. Auth currently uses a user repository backed by the JSON store.

### Frontend

```bash
cd ui
npm install
npm run dev
```

Frontend defaults:

1. Port `5173`
2. `/api` proxy to `http://localhost:8080`

## Project Documents

1. [docs/backlog.md](docs/backlog.md)
2. [docs/work-protocol.md](docs/work-protocol.md)
3. [docs/code-style.md](docs/code-style.md)
4. [docs/task-log.md](docs/task-log.md)