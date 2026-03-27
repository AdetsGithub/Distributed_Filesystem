# Distributed File System Coursework

Coursework implementation of a distributed file system with replication, coordinated by a single controller and multiple dstores.

## Prerequisites

- Java 17 (tested with Oracle JDK 17.0.2).
- `make` and a Unix-like shell (`bash`/`sh`).
- `client.jar` in the project root (required by `make client`).

### Java setup helper

The repository includes `setup-java17.sh` to set `PATH` and `JAVA_HOME`.  
Update the paths in that file to match your local installation, then run:

```sh
. setup-java17.sh
```

## Project layout

- `Controller.java`: metadata coordinator (JOIN, STORE, LOAD, REMOVE, REBALANCE).
- `Dstore.java`: storage node process, stores files in its assigned folder.
- `Index.java`: in-memory file index and file statuses.
- `Protocol.java`: protocol message tokens shared across components.
- `ClientMain.java`: example client driver (uses `Client` from `client.jar`).
- `Makefile`: compile/run shortcuts for controller, dstore, and client.

## Runbook

Start components in this order using separate terminals: controller -> dstores -> client.

### 1) Start controller

```sh
make controller R=3
```

Notes:
- `R` is required (replication factor).
- Makefile default invocation is:
  - `java Controller 12355 <R> 5000 15000`
  - Controller port: `12355`
  - Timeout: `5000` ms
  - Rebalance period argument: `15000`

### 2) Start dstores (repeat for each node)

```sh
make dstore P=12346 FOLDER=./sto_1
make dstore P=12347 FOLDER=./sto_2
make dstore P=12348 FOLDER=./sto_3
```

Notes:
- `P` must be unique for each dstore.
- `FOLDER` must be unique per dstore.
- Start at least `R` dstores (`N >= R`) for the controller to serve client operations.
- Dstore default invocation is:
  - `java Dstore <P> 12355 5000 <FOLDER>`

### 3) Run client

```sh
make client
```

Notes:
- `make client` compiles/runs `ClientMain.java` with `client.jar` on the classpath.
- `ClientMain` expects a `to_store` folder to exist.
- `ClientMain` creates `downloads` automatically if missing.
- Modify `ClientMain.java` to change test workload/client operations.

## Runtime behavior notes

- Controller is the single metadata authority.
- Files are replicated to satisfy `R`.
- Rebalancing is periodic and also triggered by joins.
- Dstore initializes its storage folder on startup and clears existing contents.

## Makefile maintenance commands

```sh
make clean
```

- Removes compiled Java classes (`*.class`).

```sh
make fclean
```

- Runs `clean`, then removes `*.log`, `downloads/*.txt`, and paths matching `dstore*`.

## Submission validation (optional)

Use `validate_submission.sh` to run a packaging/startup validation flow for coursework submissions:

```sh
./validate_submission.sh <submission.zip> [wait_seconds]
```

What it does:
- Unzips into `tmp/`, compiles into `run/`.
- Runs Controller and 3 Dstores with Java Security Manager and `my_policy.policy`.
- Checks required files and basic startup behavior.

This script is separate from the normal development workflow based on `make`.

## Troubleshooting

- `client.jar` errors (`cannot find symbol Client` / classpath issues):
  - Ensure `client.jar` is present in project root.
- Controller or dstore fails to start:
  - Check for port conflicts (`12355` for controller, unique `P` per dstore).
- Client fails immediately with missing upload folder:
  - Create `to_store` in project root.
- Unexpected data loss in dstore folders:
  - Dstore startup clears its configured folder.
- Cleanup removed unexpected files:
  - `make fclean` removes paths matching `dstore*`; use carefully with folder naming.
