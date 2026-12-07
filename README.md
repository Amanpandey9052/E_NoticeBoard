# E-Noticeboard

A console-based Java application for managing college notices, students, admins, and target groups.

> **Purpose:** This project was built specifically to practice **JDBC (Java Database Connectivity)** by **manually writing all CRUD (Create, Read, Update, Delete) operations** using `Connection`, `PreparedStatement`, `ResultSet`, and raw SQL queries against an SQLite database—without relying on any ORM framework.

## Tech Stack

- **Language:** Java (Java SE 21)
- **Database:** SQLite (`Notices.db`)
- **Database Connectivity:** JDBC (`sqlite-jdbc`)

## Project Structure

```text
src/in/ac/mitmeerut/
├── app/
│   └── NoticeBoardApp.java             # Menu-driven CLI entry point
├── controller/                         # Request handling layer
│   ├── AdminController.java
│   ├── NoticeController.java
│   ├── NoticeGroupController.java
│   ├── NoticeTargetGroupController.java
│   ├── StudentController.java
│   └── StudentGroupController.java
├── service/                            # Business logic & validation layer
│   ├── AdminService.java
│   ├── NoticeGroupService.java
│   ├── NoticeService.java
│   ├── NoticeTargetGroupService.java
│   ├── StudentGroupService.java
│   └── StudentService.java
├── repository/                         # Manual JDBC CRUD layer
│   ├── AdminRepository.java
│   ├── NoticeGroupRepository.java
│   ├── NoticeRepository.java
│   ├── NoticeTargetGroupRepository.java
│   ├── StudentGroupRespository.java
│   └── StudentRepository.java
├── entity/                             # Domain models & enums
│   ├── Admin.java
│   ├── Notice.java
│   ├── NoticeCategory.java
│   ├── NoticeGroup.java
│   └── Student.java
├── exception/                          # Custom domain exceptions
│   ├── InvalidAdminException.java
│   ├── InvalidNoticeCategory.java
│   ├── InvalidNoticeException.java
│   ├── InvalidNoticeGroupException.java
│   ├── InvalidNoticeTargetGroupException.java
│   └── InvalidStudentException.java
└── util/                               # Database connection & schema setup
    ├── DBConnection.java
    └── DBSetup.java
```

## Modules & Features

The application provides an interactive CLI with six modules:

1. **Student** — Insert, update, delete, find by ID, and list all students.
2. **Admin** — Manage admin records.
3. **Notice Group** — Create and manage groups used to categorize recipients.
4. **Notice** — Create, update, delete, and query notices with title, description, category, and timestamp.
5. **Student Group Mapping** — Map students to notice groups (`student_group`).
6. **Notice Target Group Mapping** — Assign notices to target groups (`notice_target_group`).

## Database Schema

`DBSetup.java` initializes the following SQLite tables in `Notices.db`:

- `student` (`id`, `name`, `department`, `year`)
- `admin` (`id`, `name`)
- `notice_group` (`group_id`, `group_name`)
- `student_group` (`student_id`, `group_id`)
- `notice` (`notice_id`, `title`, `description`, `category`, `created_at`)
- `notice_target_group` (`notice_id`, `group_id`)

## Getting Started

### Prerequisites

- **JDK 21** or higher
- **SQLite JDBC Driver** (e.g., `sqlite-jdbc-3.50.3.0.jar`)

### Setup & Run

1. Download the `sqlite-jdbc` JAR and place it in a known location (or add it to your IDE build path).
2. If running for the first time without an existing `Notices.db`, uncomment `createDB();` inside `main` in [NoticeBoardApp.java](src/in/ac/mitmeerut/app/NoticeBoardApp.java) so `DBSetup.createTables()` creates the tables.
3. Compile and run from the project root (update the path to your `sqlite-jdbc` JAR):

```bash
# Compile
javac -d bin -cp "path/to/sqlite-jdbc.jar" $(find src -name "*.java")

# Run (Linux/macOS)
java -cp "bin:path/to/sqlite-jdbc.jar" in.ac.mitmeerut.app.NoticeBoardApp
```

On Windows PowerShell:

```powershell
# Compile
$files = Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName }
javac -d bin -cp "path\to\sqlite-jdbc.jar" $files

# Run
java -cp "bin;path\to\sqlite-jdbc.jar" in.ac.mitmeerut.app.NoticeBoardApp
```
