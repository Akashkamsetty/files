# Maven Hibernate Project — fsadexam

## Project Structure

```
HibernateProject/
├── pom.xml
├── setup_database.sql
└── src/
    └── main/
        ├── java/
        │   └── com/klef/fsad/exam/
        │       ├── Project.java       ← Entity class
        │       └── ClientDemo.java    ← Client class (main)
        └── resources/
            └── hibernate.cfg.xml     ← Hibernate configuration
```

## Requirements

- Java 11+
- Maven 3.6+
- MySQL 8.x running on localhost:3306

---

## Step 1 — Setup the Database

Open MySQL and run:

```sql
CREATE DATABASE IF NOT EXISTS fsadexam;
```

Or run the full script:

```bash
mysql -u root -p < setup_database.sql
```

---

## Step 2 — Configure DB Credentials

Edit `src/main/resources/hibernate.cfg.xml` and update:

```xml
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">root</property>
```

Change `root` / `root` to your actual MySQL username and password.

---

## Step 3 — Build the Project

```bash
mvn clean package
```

---

## Step 4 — Run the Project

In your IDE (Eclipse / IntelliJ), right-click `ClientDemo.java` → **Run As → Java Application**.

Or from terminal:

```bash
mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
```

---

## Operations Performed

| Operation | Description |
|-----------|-------------|
| **I**     | `session.save(project)` — Inserts a new `Project` record into the `fsadexam` database |
| **II**    | `session.get(Project.class, id)` — Retrieves the saved record by its auto-generated ID |

---

## Expected Console Output

```
=== Maven Hibernate Project - fsadexam ===

Hibernate: insert into project (budget, date, description, name, status, team_size) values (?, ?, ?, ?, ?, ?)

[INSERT] Project saved successfully.
Generated ID : 1

Hibernate: select project0_.id as id1_0_0_, ... from project project0_ where project0_.id=?

[VIEW] Project retrieved successfully:
Project {
  ID          = 1
  Name        = Smart Campus Portal
  Description = A web-based portal for managing campus resources and student activities.
  Date        = 2026-03-12
  Status      = In Progress
  Team Size   = 5
  Budget      = 150000.0
}

=== Operations Completed ===
```

---

## Package
`com.klef.fsad.exam`

## Database
`fsadexam`
