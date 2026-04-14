# Hotel Management System
### DBMS Lab - Experiment No. 11
**Aim:** Design Simple GUI and Backend Connectivity

---

## Technology Stack
- **Language:** Java (Swing for GUI)
- **Database:** MySQL
- **Connectivity:** JDBC

## Features
- Room Management (Add / Delete / View rooms)
- Guest Management (Add / Delete / View guests)
- Booking System (Check-In / Check-Out)
- Test Database Connection button

---

## How to Run

### Prerequisites
1. **Java JDK** installed (JDK 8 or above)
2. **MySQL Server** installed and running
3. **MySQL Connector JAR** (`mysql-connector-j-8.x.x.jar`)
   - Download from: https://dev.mysql.com/downloads/connector/j/
   - Or copy from `C:\Program Files\Java\jre7\lib\ext\` if already installed

### Step 1: Setup the Database
Open MySQL terminal and run:
```sql
source schema.sql;
```
Or paste the contents of `schema.sql` in MySQL Workbench.

### Step 2: Configure Database Credentials
Edit `DBConnection.java` and set your MySQL credentials:
```java
private static final String URL      = "jdbc:mysql://localhost:3306/hotel_management";
private static final String USERNAME = "root";
private static final String PASSWORD = "";  // ← Enter your MySQL password
```

### Step 3: Compile
Open Command Prompt in this folder and run:
```cmd
javac -cp .;mysql-connector-j-8.x.x.jar *.java
```
*(Replace `mysql-connector-j-8.x.x.jar` with your actual JAR filename)*

### Step 4: Run
```cmd
java -cp .;mysql-connector-j-8.x.x.jar HotelManagement
```

---

## File Structure
```
HotelManagement/
├── schema.sql              # MySQL database schema + sample data
├── DBConnection.java       # JDBC connection helper class
├── HotelManagement.java    # Main GUI application (Swing)
└── README.md               # This file
```

## 5 Steps of JDBC (as per Lab Manual)
1. **Register the Driver** — `Class.forName("com.mysql.cj.jdbc.Driver")`
2. **Create a Connection** — `DriverManager.getConnection(url, user, pass)`
3. **Create SQL Statement** — `conn.createStatement()` / `conn.prepareStatement()`
4. **Execute SQL Statement** — `stmt.executeQuery()` / `ps.executeUpdate()`
5. **Close the Connection** — `conn.close()`
