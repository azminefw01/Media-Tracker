# Media Tracker

A Java desktop application for organizing movies, games, anime, series, books, and comics in a personal media library.

Media Tracker combines a shared media catalog with individual user libraries. Users can register, sign in, find titles, track their progress, and manage their accounts. A JavaFX interface sits on top of a layered Java backend, with MySQL persistence accessed through JDBC.

**Status:** V1 complete.

## Features

### Accounts and authentication

- Register an account and sign in with a username and password.
- Store password hashes using BCrypt.
- Maintain the active user through a shared application session.
- Change the current user's username, email, and password.
- Require the existing password before accepting a password change.
- Delete the current account and end its session after successful deletion.
- Validate user input and reject duplicate registrations.

### Shared media catalog

- Organize titles by media type: `MOVIE`, `GAME`, `ANIME`, `SERIES`, `BOOK`, and `COMICS`.
- Search the catalog by title.
- Combine title search with a media-type filter.
- Keep shared title information separate from each user's tracking information.

### Personal library

- Add catalog entries to the signed-in user's library.
- Track media using `TODO`, `IN_PROGRESS`, `PAUSED`, `DROPPED`, `COMPLETED`, and `BACKLOG` statuses.
- Apply status changes through validated domain operations.
- Record when an entry is added and when it is completed.
- Filter by status or media type.
- Combine optional title, type, and status filters in a single search.
- Enforce ownership checks when accessing or modifying personal library entries.

### Desktop interface and persistence

- JavaFX interface with CSS styling.
- Registration, login, catalog, library, and account workflows.
- Persistent MySQL storage across application restarts.
- Error feedback for invalid operations and database failures.

## Technology Stack

| Technology | Purpose |
| --- | --- |
| Java 22 | Application and business logic |
| JavaFX / OpenJFX 22.0.2 | Desktop user interface |
| CSS | Interface styling |
| JDBC | Explicit database access |
| MySQL | Relational persistence |
| MySQL Connector/J 8.4.0 | JDBC driver |
| BCrypt 0.10.2 | Password hashing and verification |
| Maven | Dependency management and build lifecycle |
| JUnit Jupiter 5.13.4 | Test support |

V1 uses plain Java services and JDBC repositories. Spring Boot, an ORM, and a REST API are outside this release's scope. This keeps business rules, SQL, transaction handling, and dependency wiring explicit.

## Architecture

The application separates presentation, business rules, and persistence. Domain models represent users, shared media, and personal library entries.

| Component | Responsibility |
| --- | --- |
| JavaFX views | Display application state, collect input, and present feedback |
| Controllers | Expose application operations to the interface |
| Services | Coordinate validation, authentication, authorization, and business operations |
| Repositories | Execute JDBC queries and map database records to models |
| Models | Represent domain data and enforce entity-level rules |
| Application wiring | Initialize dependencies and manage the application lifecycle |

`MTApplication` assembles the repositories, services, controllers, and shared `UserSession`. The JavaFX launcher is `com.mt.ui.JavaFxLauncher`.

Authentication verifies credentials. Authorization checks whether the signed-in user may perform an operation. Personal-library services use the active session and ownership checks rather than trusting a user ID supplied by the interface.

## Data Model

The database separates shared catalog data from user-specific tracking data:

| Table | Main fields | Purpose |
| --- | --- | --- |
| `users` | `user_id`, `username`, `email`, `password_hash`, `created_at`, `updated_at` | Account information |
| `medias` | `media_id`, `title`, `media_type`, `inserted_at` | Shared media catalog |
| `user_medias` | `user_media_id`, `user_id`, `media_id`, `media_status`, `added_at`, `completed_at` | Personal library entries |

Each personal library entry belongs to one user and references one catalog item. Multiple users can track the same title while maintaining independent statuses and timestamps.

Usernames and email addresses are unique. Catalog entries distinguish titles by their title/type combination. Updates to a personal library entry preserve its owning user and referenced media.

## Getting Started

### Prerequisites

- JDK 22
- Maven
- A running MySQL server
- A local copy of this repository

Run the following commands to check your Java and Maven installations:

```bash
java -version
mvn -version
```

Maven must use JDK 22 for the project's configured Java release.

### 1. Open the project

Clone or download this repository, then open a terminal in the project root containing `pom.xml`. An IDE can also import it as a Maven project.

### 2. Prepare the database

The database schema is included in the project's resources folder. Run that SQL script in MySQL to initialize the application's database tables: `users`, `medias`, and `user_medias`.

The application connects to MySQL using the following default settings:

- **Host:** `localhost`
- **Port:** `3306`
- **Database:** `media_tracker`
- **Username:** `root`
- **Password:** Retrieved from the `DB_PASSWORD` environment variable.

Before running the application, configure the `DB_PASSWORD` environment variable with your local MySQL password.

**In IntelliJ IDEA:**

1. Navigate to **Run → Edit Configurations...**
2. Select your Java application or Maven `javafx:run` configuration.
3. Under **Environment variables**, add:
   ```
   DB_PASSWORD=your_mysql_password
   ```
4. Apply the changes and run the application.

> **Note:** If running the application through Maven's `javafx:run` goal, ensure that `DB_PASSWORD` is also configured in the Maven run configuration. Environment variables defined in the standard Java run configuration are not automatically shared with Maven.

Keep local database credentials out of version control. Never commit actual passwords or configuration files containing sensitive information to the repository.
### 3. Compile

```bash
mvn clean compile
```

Maven resolves the dependencies declared in `pom.xml`.

### 4. Launch

```bash
mvn javafx:run
```

The configured entry point is:

```text
com.mt.ui.JavaFxLauncher
```

Ensure MySQL is available before launching the application.

## Typical Workflow

1. Register an account and sign in.
2. Browse the shared catalog or search for a title.
3. Add a title to your personal library.
4. Start tracking it and update its status as you progress.
5. Use title, media-type, and status filters to find entries.
6. Manage account details from the account interface.
7. Sign out when finished. Saved library data remains available after restarting the application.

## Validation and Reliability

V1 includes checks at multiple layers:

- **Input validation:** Reject missing or invalid values before persistence.
- **Authentication:** Verify credentials against BCrypt password hashes.
- **Authorization:** Reject protected operations without a session and prevent cross-user access to personal entries.
- **Status rules:** Validate transitions instead of accepting arbitrary status changes.
- **Session consistency:** Refresh account information after successful updates.
- **Transactional account updates:** Roll back a failed update so a failure between the database write and commit does not leave a partially completed change.

### Verification performed during V1 development

| Area | Verified behavior |
| --- | --- |
| Registration and login | Input validation, duplicate rejection, login, and logout |
| User isolation | Cross-user personal-library access and logged-out operations rejected |
| Account changes | Updated account details reflected in persistence and session state |
| Password changes | Incorrect current password rejected; existing credentials remain valid |
| Account deletion | Successful deletion removes the account and logs out the session |
| Library operations | Status guards and saved status changes checked |
| Search and filtering | Catalog search and combined personal-library filters exercised |
| Restart persistence | Saved data remains available after an application restart |
| Database availability | Startup failure and outage/recovery scenarios exercised; UI responsiveness and stored data checked |
| Update rollback | Forced failure after an update leaves the previous database username unchanged |

These checks include manual integration and UI verification. They are not a claim that every scenario is covered by an automated test.

To run tests discovered by Maven:

```bash
mvn test
```

Database-dependent checks require a configured MySQL instance. Use disposable accounts and test data when exercising updates or deletion. Standalone manual test harnesses must be run separately if they are not registered as JUnit tests.

## Project Scope

Media Tracker V1 is a completed desktop application focused on account management, a shared catalog, personal tracking, search, authorization, and reliable persistence.

The project demonstrates:

- Object-oriented domain modeling and separation of concerns.
- Relational modeling for shared data and user-owned records.
- JDBC queries, joins, and optional search filters.
- Password hashing, session handling, and ownership enforcement.
- Explicit dependency wiring without a backend framework.
- Integration of a JavaFX interface with a persistent Java backend.
- Failure testing and transaction rollback verification.

Future development can build on this foundation through broader automated coverage, interface refinements, and additional tracking features. Those enhancements are separate from the completed V1 scope.
