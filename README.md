# HibernateHQLProject – Movie Entity (HQL Demo)

## Overview
A Maven-based Hibernate project demonstrating **Hibernate Query Language (HQL)**
operations on a `Movie` entity stored in the `fsadexam` MySQL database.

---

## Package Structure

```
HibernateHQLProject/
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   └── com/klef/fsad/exam/
        │       ├── Movie.java        ← Entity class
        │       └── ClientDemo.java   ← HQL operations (main class)
        └── resources/
            └── hibernate.cfg.xml    ← Hibernate configuration
```

---

## Entity: `Movie`

| Column        | Java Field | Type        | Notes                        |
|---------------|------------|-------------|------------------------------|
| `movie_id`    | id         | int (PK)    | Auto-generated               |
| `movie_name`  | name       | String      | Movie title                  |
| `release_date`| date       | LocalDate   | Release date                 |
| `status`      | status     | String      | Released / Upcoming / etc.   |
| `genre`       | genre      | String      | Action / Drama / etc.        |
| `director`    | director   | String      | Director's name              |
| `language`    | language   | String      | Telugu / Hindi / etc.        |
| `rating`      | rating     | double      | Rating out of 10             |

---

## HQL Operations

### I. Insert (Persistent Object)
```java
Movie movie = new Movie("RRR", LocalDate.of(2022,3,25), "Released",
                        "Action/Drama", "S. S. Rajamouli", "Telugu", 8.0);
session.save(movie);   // persists the object → INSERT SQL
```

### II. Update Name & Status by ID (Positional Parameters)
```java
String hql = "UPDATE Movie SET name = ?1, status = ?2 WHERE id = ?3";
Query query = session.createQuery(hql);
query.setParameter(1, newName);
query.setParameter(2, newStatus);
query.setParameter(3, id);
query.executeUpdate();
```

---

## Prerequisites

| Tool    | Version     |
|---------|-------------|
| Java    | 11 or above |
| Maven   | 3.6+        |
| MySQL   | 8.0+        |

---

## Setup & Run

### 1. Create the Database
```sql
CREATE DATABASE IF NOT EXISTS fsadexam;
```

### 2. Configure DB credentials
Edit `src/main/resources/hibernate.cfg.xml`:
```xml
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">your_password</property>
```

### 3. Build the project
```bash
mvn clean package
```

### 4. Run ClientDemo
```bash
mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
```

---

## Dependencies (pom.xml)

| Dependency              | Version        |
|-------------------------|----------------|
| hibernate-core          | 5.6.15.Final   |
| mysql-connector-java    | 8.0.33         |
| jakarta.persistence-api | 2.2.3          |

---

## Expected Console Output

```
╔═════════════════════════════════════════════════════╗
║   Hibernate HQL Demo – Movie Entity (fsadexam DB)   ║
╚═════════════════════════════════════════════════════╝

╔══════════════════════════════════════════════╗
║   I.  INSERT RECORDS (Persistent Object)     ║
╚══════════════════════════════════════════════╝
  [INSERT] Movie saved successfully with ID: 1
  [INSERT] Movie saved successfully with ID: 2
  ...

── AFTER INSERT ─────────────────────────────────
  ID    Name                            Date          Status           Language      Rating
  ──────────────────────────────────────────────────────────────────────────────────────────
  1     RRR                             2022-03-25    Released         Telugu         8.0
  ...

╔══════════════════════════════════════════════════════════════╗
║   II.  UPDATE Name & Status via HQL Positional Parameters    ║
╚══════════════════════════════════════════════════════════════╝
  [UPDATE] Movie ID 1 updated → Name: "RRR (Re-Release)", Status: "Re-Released"
  ...
```
