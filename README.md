# Java Programming Practicals (Labs 1–60)

A clean, student-friendly Java lab repository based on the practical sheet for this course. The sheet groups the work into **20 practical sections**, covering Lab 1 through Lab 60. Each section includes a focused Java program and a matching guide with its aim, concept, run instructions and result notes.

> **Learning note:** Use the code as a worked lab reference. Run it yourself, change the sample values, and make sure you can explain the logic during your practical viva. Do not submit output as personally executed unless you have run it on your own system.

## Contents

| Labs | Practical | Main concept |
|---|---|---|
| 1–3 | Collections Record Manager | ArrayList, HashSet, HashMap, Comparator |
| 4–6 | Thread Creation | Thread, Runnable, start(), join() |
| 7–9 | Thread Control | sleep(), join(), interrupt() |
| 10–12 | Thread Lifecycle | Thread states, daemon, priority |
| 13–15 | Race Condition and Synchronization | Shared state, synchronized methods |
| 16–18 | Synchronized Blocks | Monitors and critical sections |
| 19–21 | Producer–Consumer | wait(), notifyAll(), bounded buffer |
| 22–24 | ExecutorService | Fixed thread pool, shutdown, awaitTermination |
| 25–27 | Callable and Future | Callable, Future, ScheduledExecutorService |
| 28–30 | JDBC Basics | DriverManager, Statement, ResultSet |
| 31–33 | JDBC Query and Update | executeQuery(), executeUpdate() |
| 34–36 | PreparedStatement | Parameter binding and parameterized SQL |
| 37–39 | JDBC CRUD Menu | Create, Read, Update, Delete |
| 40–42 | ResultSet Mapping | Getters, Java objects, ArrayList |
| 43–46 | JDBC Metadata | ResultSetMetaData, DatabaseMetaData |
| 47–49 | Transactions | commit(), rollback(), SQLException |
| 50–51 | Lambda and Functional Interfaces | Comparator, Predicate, Consumer, Supplier |
| 52–55 | Stream API | Intermediate and terminal operations |
| 56–57 | Collectors | grouping, partitioning, counting, summaries |
| 58–60 | Generics and File Handling | Generic types, BufferedReader, BufferedWriter |

## Project structure

```text
Java-Practicals-Final/
├── .github/workflows/java.yml   # Compile check on GitHub
├── docs/                        # 20 practical guides (one per lab range)
├── sql/setup.sql                # MySQL database and sample tables
├── src/main/java/practicals/    # Java source files
├── .gitignore
├── PRACTICAL-MAP.md
├── pom.xml
└── README.md
```

## Requirements

- JDK 17 or later
- IntelliJ IDEA, Eclipse or VS Code with Java support
- Maven 3.8+ (or use the Maven wrapper in your IDE)
- MySQL Server 8.x and MySQL Workbench for Labs 28–49

## Run a non-JDBC practical

1. Download and extract this repository.
2. Open the extracted `Java-Practicals-Final` folder in IntelliJ IDEA.
3. Import it as a Maven project and wait for dependency resolution.
4. Open a Java file under `src/main/java/practicals/`.
5. Run the class using the green icon beside `main()`.

You can also use Maven from the project directory:

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="practicals.P01_CollectionsRecordManager"
```

Replace the class name with the one listed in `PRACTICAL-MAP.md` to run another practical.

## MySQL setup for Labs 28–49

1. Start MySQL Server.
2. Open MySQL Workbench and run [`sql/setup.sql`](sql/setup.sql). This creates the `java_practicals` database, the `Student` table and sample rows.
3. Set the connection environment variables before running a JDBC class. The default URL is `jdbc:mysql://localhost:3306/java_practicals` and the default user is `root`; set your own password locally.

**Windows PowerShell** (replace the password with your local MySQL password):

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/java_practicals"
$env:DB_USER="root"
$env:DB_PASSWORD="your_mysql_password"
```

**Windows Command Prompt:**

```bat
set DB_URL=jdbc:mysql://localhost:3306/java_practicals
set DB_USER=root
set DB_PASSWORD=your_mysql_password
```

Then run the relevant class, for example:

```bash
mvn exec:java -Dexec.mainClass="practicals.P10_JdbcBasicStatement"
```

The JDBC examples create or modify sample data. Use only the practice database. Never commit your database password or other credentials to GitHub.

## Verification

A GitHub Actions workflow compiles the Maven project with Java 17 on each push and pull request. This checks compilation; it does not execute database-dependent examples because those require your own MySQL server and credentials.

Before a university submission, run each practical on your own computer and keep your actual output/screenshots if your instructor asks for proof of execution. Thread message order can vary between runs.

## Author

Prepared as a Java practical learning and portfolio repository.

**Created by Dimple**
