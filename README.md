# Online Voting Management System

A file-based election system written in Java. Voters register and vote from a console application, an admin manages candidates and results, and a small set of JSP pages shows candidates and live results in a browser.

Built as a Semester I Java (OOP) project and later improved.

## Features

**Voter (console)**
- Register with a name and a 4-digit PIN; a voter ID (`V001`, `V002`, ...) is generated automatically
- Log in with voter ID and PIN
- View candidates and cast one vote (PIN is re-entered to confirm)
- A second vote attempt is blocked (`AlreadyVotedException`)

**Admin (console)**
- Login (username/password check)
- Add, view, edit, delete and search candidates
- View results and export them to `results_export.txt`

**Web pages (JSP, read-only)**
- Home page, candidate list, and results table
- Refresh button and a Download Results button (a text file of the current results)

## Quick start (console)

Requires JDK 17 or later.

```
javac *.java
java Main
```

On Windows you can also double-click `StartVotingSystem.bat`.

The admin login is hard-coded in `Admin.java` (see Known limitations). Add at least one candidate as admin before voters can vote.

## Web pages (optional)

The JSP pages need a servlet container such as Apache Tomcat (tested with Tomcat 8.5.96 from XAMPP on JDK 17).

1. Start the console app once (`java Main`) so the data files exist, then add some candidates.
2. Copy the `election-web` folder into Tomcat's `webapps` directory (for XAMPP: `C:\xampp\tomcat\webapps`).
3. Start Tomcat and open `http://localhost:8080/election-web/`.

The console and the web pages share the same data automatically, because both read and write the folder described below. Registering and voting happen only in the console; the web pages only display data.

## Where the data is stored

All data is plain text, one record per line, fields separated by `|`. The files live in `election-data` inside your user folder (for example `C:\Users\<you>\election-data`). Nothing is stored inside the project, so no personal data ends up in the repository.

To use a different folder, start the console with `java -Delection.data=<folder> Main`. The JSP pages read the default folder.

| File | Format | Purpose |
|------|--------|---------|
| `candidates.txt` | `id\|name\|votes` | Candidates and their vote counts |
| `voters.txt` | `voterId\|name\|pin\|hasVoted` | Registered voters |
| `votes.txt` | `voterId\|candidateId\|timestamp` | Log of each vote cast |
| `results_export.txt` | text report | Written by the admin "Export Results" option |

The first three files are created automatically (empty) the first time the console starts.

## Project structure

| File | Role |
|------|------|
| `Main.java` | Entry point |
| `ElectionSystem.java` | Menus and user flows (main menu, admin, voter) |
| `FileManager.java` | All file reading and writing |
| `User.java` | Abstract base class for `Admin` and `Voter` |
| `Admin.java` / `Voter.java` | Subclasses with their own menus |
| `Candidate.java` | Candidate model (implements `Displayable`) |
| `Displayable.java` | Interface with `showDetails()` |
| `AlreadyVotedException.java` | Custom checked exception |
| `election-web/` | The web pages: `index.jsp`, `candidates.jsp`, `results.jsp`, `download.jsp` |
| `StartVotingSystem.bat` | Windows launcher (`java Main`) |

## OOP concepts used

- **Abstraction:** abstract class `User` with abstract `displayMenu()`
- **Inheritance:** `Admin` and `Voter` extend `User`
- **Polymorphism:** each subclass overrides `displayMenu()`
- **Interface:** `Displayable`, implemented by `Candidate`
- **Encapsulation:** private fields with getters/setters
- **Custom exception:** `AlreadyVotedException`
- **File I/O:** `BufferedReader` / `BufferedWriter` through `FileManager`

## Known limitations

This is a learning project, not a production voting system.

- PINs are stored in plain text, and the admin password is hard-coded.
- `votes.txt` links each voter to a candidate, so votes are not anonymous.
- Plain files have no locking, so two programs writing at once could corrupt data.
- Voter IDs are generated from the line count of `voters.txt`.
- Registration and voting are console-only.
- The JSP pages find the data folder through the user's home directory, so Tomcat must run as the same Windows user as the console app.

## Possible future work

- Hash PINs and move credentials out of the source code
- Replace the text files with a database (MySQL via JDBC)
- Add registration and voting to the web interface
- Add unit tests

## Author

Ansh Shahu — [github.com/Ansh-Shahu](https://github.com/Ansh-Shahu)