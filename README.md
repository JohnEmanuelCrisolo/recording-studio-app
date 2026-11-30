# 🎵 RecordingStudioConsoleApp

A Java console application for managing a recording studio's catalog of **artists, albums, songs, users, and playlists**. Built with **JDBC and MySQL** using a clean **3-tier architecture**, and built as my final project for the **Programming (Java) NC III** course.

---

## Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Architecture](#architecture)
- [Project Structure](#project-structure)
- [Database Design](#database-design)
- [Use Cases](#use-cases)
- [Getting Started](#getting-started)
- [Running the App](#running-the-app)
- [Sample Usage](#sample-usage)
- [Design Decisions](#design-decisions)
- [Troubleshooting](#troubleshooting)
- [Author](#author)

---

## Features


- - **CRUD management** for artists, albums, songs, playlists, and user accounts.
- **One playlist per user**, enforced by a unique index on `playlists.user_id` in the supplied SQL schema.
- **Archive and restore** for artists, albums, songs, users, and playlists. Management menus also offer permanent deletion.
- **Keyword search** for artists, albums, songs, users, and playlists.
- **Login and registration** with BCrypt password hashing.
- **Role-based menus:**
- `USER`: browse artists, albums, and songs; search songs; manage playlists and add or remove playlist songs.
- `ADMIN`: manage artists, albums, songs, and users.
- **Many-to-many playlist songs**, stored in the `playlist_songs` table.
- **Console usability** with aligned tables, action feedback, Enter-to-continue screen clearing, and refreshed lists after successful changes.
- **Parameterized SQL:** user-provided values in database operations are passed through `PreparedStatement` parameters.

---

## Tech Stack

| Area | Technology |
|---|---|
| Language | Java 17 |
| Database | MySQL 8.x |
| Data access | JDBC (`PreparedStatement`, try-with-resources) |
| Build tool | Maven |
| Password hashing | jBCrypt (`org.mindrot:jbcrypt`) |
| IDE (recommended) | IntelliJ IDEA |

---

## Architecture

The app follows a **3-tier architecture** with a strict one-way flow:

```
┌──────────────────────┐
│  Presentation Tier   │   Views: Scanner input, System.out output
└──────────┬───────────┘
           │ calls
┌──────────▼───────────┐
│     Service Tier     │   Business logic and validation
└──────────┬───────────┘
           │ calls
┌──────────▼───────────┐
│  Data Access Tier    │   Repositories: JDBC and SQL only
└──────────┬───────────┘
           │
        ┌──▼──┐
        │MySQL│
        └─────┘
```

| Tier | Responsibility | Must **not** |
|---|---|---|
| **Presentation** | Show menus, read input, display results and messages | Contain SQL or business rules |
| **Service** | Validate data, enforce rules, coordinate repositories | Read input or print UI messages |
| **Repository** | Run SQL through JDBC, map rows to objects | Print messages or validate business rules |

The **model** package (plain Java objects) and **config** package (database connection) are shared by all tiers.

**Key principles applied:** Separation of Concerns, DRY, composition over inheritance (constructor injection), and programming to interfaces.

---

## Project Structure


```
RecordingStudioCliApp
├── README_student.md
├── pom.xml
├── recording_studio_db (4).sql
└── src
    └── main
        ├── java
        │   └── com
        │       └── joysistvi
        │           └── recordingapp
        │               ├── App.java
        │               ├── config
        │               │   └── DbConnection.java
        │               ├── model
        │               │   ├── Album.java
        │               │   ├── Artists.java
        │               │   ├── Playlist.java
        │               │   ├── Song.java
        │               │   └── User.java
        │               ├── repository
        │               │   ├── AlbumRepository.java
        │               │   ├── AlbumRepositoryImpl.java
        │               │   ├── ArtistRepository.java
        │               │   ├── ArtistRepositoryImpl.java
        │               │   ├── PlaylistRepository.java
        │               │   ├── PlaylistRepositoryImpl.java
        │               │   ├── SongRepository.java
        │               │   ├── SongRepositoryImpl.java
        │               │   ├── UserRepository.java
        │               │   └── UserRepositoryImpl.java
        │               ├── service
        │               │   ├── AlbumService.java
        │               │   ├── AlbumServiceImpl.java
        │               │   ├── ArtistService.java
        │               │   ├── ArtistServiceImpl.java
        │               │   ├── PlaylistService.java
        │               │   ├── PlaylistServiceImpl.java
        │               │   ├── SongService.java
        │               │   ├── SongServiceImpl.java
        │               │   ├── UserService.java
        │               │   └── UserServiceImpl.java
        │               └── view
        │                   ├── AlbumView.java
        │                   ├── ArtistView.java
        │                   ├── ConsoleUtil.java
        │                   ├── PlaylistView.java
        │                   ├── SongView.java
        │                   ├── TableFormatter.java
        │                   └── UserView.java
        └── resources
            └── META-INF
                └── MANIFEST.MF
```

---

## Database Design

**Database name:** `recording_studio_db`

### Entity relationships

- An **Artist** can have many **Albums**; each album belongs to one artist.
- An **Album** can contain many **Songs**; each song belongs to one album.
- A **User** can have zero or one **Playlist**; each playlist belongs to one user. The unique index on `playlists.user_id` enforces at most one playlist per user.
- **Playlists** and **Songs** have a many-to-many relationship through `playlist_songs`.

```mermaid
erDiagram
    ARTISTS ||--o{ ALBUMS : creates
    ALBUMS ||--o{ SONGS : contains
    USERS ||--o| PLAYLISTS : has
    PLAYLISTS ||--o{ PLAYLIST_SONGS : contains
    SONGS ||--o{ PLAYLIST_SONGS : appears_in

    ARTISTS {
        int id PK
        varchar name
        tinyint is_archived
    }
    ALBUMS {
        int id PK
        varchar name
        int year
        int artist_id FK
        int is_archived
    }
    SONGS {
        int id PK
        varchar title
        varchar genre
        varchar length
        int album_id FK
        tinyint is_archived
    }
    USERS {
        int id PK
        varchar username UK
        varchar password
        varchar email UK
        varchar role
        timestamp created_at
        tinyint is_archived
    }
    PLAYLISTS {
        int id PK
        varchar name
        timestamp date_created
        int user_id FK, UK
        int is_archived
    }
    PLAYLIST_SONGS {
        int playlist_id PK, FK
        int song_id PK, FK
    }
```

### Tables

| Table | Columns |
|---|---|
| `artists` | `id`, `name`, `is_archived` |
| `albums` | `id`, `name`, `year`, `artist_id` (FK), `is_archived` |
| `songs` | `id`, `title`, `genre`, `length` (text, e.g. `3:45`), `album_id` (FK), `is_archived` |
| `users` | `id`, `username` (unique), `password`, `email` (unique), `role` (default `USER`), `created_at`, `is_archived` |
| `playlists` | `id`, `name`, `date_created`, `user_id` (FK, UNIQUE), `is_archived` |
| `playlist_songs` | `playlist_id` (FK), `song_id` (FK), composite primary key |

---

## Use Cases

> 📝 **REPLACE / REVIEW:** Match this to your own use case diagram (you can embed it with `![Use Case Diagram](screenshots/use-case.png)`).

**Both actors:**
- Login

**User:**
- Register Account
- Browse Artists, Albums, and Songs
- Search Songs
- Manage Playlists
- Add / Remove Songs in Playlists

**Admin:**
- Manage Artists, including archive and restore
- Manage Albums, including archive and restore
- Manage Songs, including archive and restore
- Manage Users, including archive and restore

> Self-registration creates accounts with the `USER` role. Admin accounts are added through the database.


---

## Getting Started

### Prerequisites

- **JDK 17** or newer
- **MySQL 8.x** running locally
- **Maven 3.8+** (or use the one bundled with IntelliJ IDEA)
- Git

### 1. Clone the repository

```bash
git clone https://github.com/JohnEmanuelCrisolo/recording-studio-app.git
cd recording-studio-app
```

### 2. Create the database

Run the script in MySQL Workbench or the MySQL CLI:

```bash
mysql -u root -p < database/schema.sql
```

This creates the `recording_studio` database, all tables, and some sample artists, albums, and songs.

### 3. Configure the connection

Open `src/main/java/com/joysistvi/recordingapp/config/DbConnection.java` and update the credentials:

```java
private static final String URL = "jdbc:mysql://localhost:3306/recording_studio";
private static final String USER = "root";
private static final String PASSWORD = "";
```

> ⚠️ Never commit real passwords to GitHub. Keep your local credentials out of version control, or load them from environment variables.

### 4. Create an admin account (optional)

1. Run the app and register a normal account.
2. Promote it in MySQL:

```sql
UPDATE users SET role = 'ADMIN' WHERE username = 'your_username';
```

---

## Running the App

### Option A: From IntelliJ IDEA

1. Open the project and let Maven import the dependencies.
2. Run `App.java`.
3. (Optional) To enable screen clearing, turn on **Run Configuration → Modify options → Emulate terminal in output console**.

### Option B: From the terminal (runnable JAR)

The project uses the **Maven Shade Plugin** to bundle the MySQL driver into one jar.

```bash
mvn clean package
java -jar target/RecordingStudioConsoleApp-1.0-SNAPSHOT.jar
```

> Running with `mvn exec:java` can fail with `No suitable driver found`, because the plugin uses an isolated classloader. Use the shaded jar instead.

### Option C: Build the jar with IntelliJ Artifacts

This method builds a runnable `.jar` directly from IntelliJ, without Maven.

#### Step 1: Create the artifact

1. Go to **File → Project Structure → Artifacts**.
2. Click **+ (Add) → JAR → From modules with dependencies**.
3. Under **Main Class**, select `App` (the class that contains the `main()` method).
4. Leave the other settings as default, then click **OK**.
5. Click **Apply**, then **OK**.

#### Step 2: Build the artifact

1. Go to **Build → Build Artifacts**.
2. Select your artifact (for example, `RecordingStudioCliApp:jar`) and click **Build**.
3. Wait for the progress bar at the bottom right of IntelliJ to finish.

#### Step 3: Find the artifact folder name

Open a terminal (the IntelliJ Terminal tab works) in your project's root folder, then list the contents of `out\artifacts`:

```powershell
dir out\artifacts
```

The folder name shown is your artifact folder (for example, `RecordingStudioCliApp_jar`).

> The folder name matches your artifact name, with `:jar` shown as `_jar`.

#### Step 4: Go into the artifact folder

Use a **relative path** (do not start with `\`):

```powershell
cd out\artifacts\RecordingStudioCliApp_jar
dir
```

The `dir` command shows the `.jar` file inside (for example, `RecordingStudioCliApp.jar`).

> **Common mistake:** `cd \out\artifacts\...` starts with a backslash, which means "from the root of the drive" (`C:\`), so the path is not found. Remove the leading `\`.

#### Step 5: Run the jar

```powershell
java -jar RecordingStudioCliApp.jar
```

Use the exact `.jar` filename shown by `dir`.

#### Notes

- Run these commands from your project root so the relative paths work.
- Rebuild the artifact (**Build → Build Artifacts → Rebuild**) every time you change the code, otherwise the jar will run the old version.
- Make sure MySQL is running and the credentials in `DbConnection.java` are correct before running.

---

## Sample Usage

### Application Screenshots

#### Login Menu
![Login Menu](screenshots/login.png)

#### Admin Menu
![Admin Menu](screenshots/admin.png)

#### User Menu
![User Menu](screenshots/user.png)

```

===== Recording Studio Application =====
1. Login
2. Register
0. Exit
Enter choice: 1

----- User Login -----
Enter username: ADMIN123
Enter password: ADMIN123
Login successful!

Press Enter to continue...

===== USER DASHBOARD =====
Logged in as: ADMIN123 (USER)
1. Browse Artists, Albums, Songs
2. Search Songs
3. Manage Playlist
4. Add / Remove Songs in Playlist
0. Logout
Enter choice: 1

===== Browse Catalog =====
1. Browse Artists
2. Browse Albums
3. Browse Songs
0. Back
Enter choice: 2

----- Albums -----
+------+----------------------+----------+----------------------+
| ID   | Name                 | Year     | Artist               |
+------+----------------------+----------+----------------------+
| 1    | Silakbo              | 2025     | Cup of Joe           |
| 2    | Kolorcoaster         | 2025     | Maki                 |
| 3    | Flames               | 2025     | BINI                 |
| 4    | Andalucia            | 2025     | IV of Spades         |
| 5    | Tsaka nalang         | 2025     | Zack Tabudlo         |
+------+----------------------+----------+----------------------+

Press Enter to continue...1

===== Browse Catalog =====
1. Browse Artists
2. Browse Albums
3. Browse Songs
0. Back
Enter choice: 1

----- Artists -----
+------+---------------------------+
| ID   | Artist Name               |
+------+---------------------------+
| 1    | Cup of Joe                |
| 2    | Maki                      |
| 3    | BINI                      |
| 4    | IV of Spades              |
| 5    | Zack Tabudlo              |
+------+---------------------------+

Press Enter to continue...

```

---

## Design Decisions

 **String-based roles:** The `users.role` column is `VARCHAR`; the app compares role names without case sensitivity.
- **Archive and restore:** The database uses `is_archived` flags for artists, albums, songs, users, and playlists. Management menus also include permanent deletion.
- **BCrypt for registration:** New account passwords are hashed with BCrypt, and login checks the hash. Seeded database accounts need valid BCrypt hashes to log in.
- **Validation and feedback:** Services validate some input, while views collect input and show action results. Some services and repositories also print error messages directly.
- **Repository and service interfaces:** Interfaces separate callers from the JDBC implementations.
- **One playlist per user:** The supplied SQL schema has a unique index on `playlists.user_id`.
- **Song length stored as text:** `songs.length` uses `VARCHAR(10)` for values such as `3:45`.
- **Playlist songs use a join table:** `playlist_songs` links playlists and songs with a composite primary key.

---

## Troubleshooting

| Problem | Fix |
|---|---|
| `No suitable driver found for jdbc:mysql://...` | Run the shaded jar (`java -jar target/...jar`), not `mvn exec:java` |
| `Access denied for user 'root'` | Check the `USER` and `PASSWORD` values in `DbConnection.java` |
| `Unknown database 'recording_studio'` | Run `database/schema.sql` first |
| `Communications link failure` | Make sure the MySQL server is running on port 3306 |
| Screen does not clear in IntelliJ | Enable **Emulate terminal in output console** in the Run Configuration |
| `mvn` is not recognized (Windows) | Add Maven's `bin` folder to the `PATH` environment variable and reopen the terminal |

---

## Author

**John Emanuel H. Crisolo**
Student, Programming (Java) NC III, Joysis Tech Voc Inc.
GitHub: [@JohnEmanuelCrisolo](https://github.com/JohnEmanuelCrisolo)

This project is made possible by my trainer **Jareth Ronquillo from Joysis Tech Voc Inc.**

---

## Acknowledgements

- Course instructor: Jareth Ronquillo, Joysis Tech Voc Inc.
