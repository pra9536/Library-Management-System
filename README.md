# 📚 Library Management System
### Developed by: Prateek Yadav
### Tech Stack: Java, JDBC, MySQL, Java Swing

---

## 📁 Project Structure
```
LibraryManagementSystem/
├── src/
│   ├── Main.java                    ← Entry Point
│   ├── db/
│   │   └── DatabaseConnection.java  ← DB Connection (Singleton)
│   ├── model/
│   │   ├── Book.java                ← Book Entity (Encapsulation)
│   │   └── Member.java              ← Member Entity (Encapsulation)
│   ├── dao/
│   │   ├── BookDAO.java             ← Book CRUD Operations
│   │   ├── MemberDAO.java           ← Member CRUD Operations
│   │   └── IssueDAO.java            ← Issue/Return Operations
│   └── ui/
│       ├── MainDashboard.java       ← Main GUI Dashboard
│       ├── BookPanel.java           ← Book Management UI
│       ├── MemberPanel.java         ← Member Management UI
│       ├── IssuePanel.java          ← Issue Book UI
│       └── ReturnAndOverdue.java    ← Return & Overdue UI
└── database_setup.sql               ← MySQL Setup Script
```

---

## ⚙️ Setup Instructions

### Step 1: Setup MySQL Database
```sql
mysql -u root -p
source database_setup.sql
```

### Step 2: Update DB Password
Open `src/db/DatabaseConnection.java` and change:
```java
private static final String PASSWORD = "your_password";
```

### Step 3: Add MySQL Connector JAR
Download: mysql-connector-java-8.x.x.jar
Add to project classpath in IntelliJ IDEA:
File → Project Structure → Libraries → Add JAR

### Step 4: Run
Run `Main.java`

---

## ✨ Features
- ➕ Add / Update / Delete Books
- 👥 Register / Delete Members
- 📤 Issue Book (auto due date = 14 days)
- 📥 Return Book
- ⚠️ View Overdue Books
- 🔍 Search Books & Members
- 🔄 Real-time data refresh

---

## 🎯 OOP Concepts Used
- **Encapsulation** → Book.java, Member.java (private fields + getters/setters)
- **Abstraction** → DAO classes hide DB logic from UI
- **Inheritance** → Swing components extended
- **Exception Handling** → All DB operations wrapped in try-catch
- **Collections** → ArrayList used for storing results

---

## 💡 Interview Points
1. Used **PreparedStatement** instead of Statement → prevents SQL Injection
2. Used **Singleton Pattern** for Database Connection → only one connection
3. Used **DAO Pattern** → separates business logic from UI
4. **FOREIGN KEY constraints** in MySQL → data integrity
5. **Auto due date** calculation using MySQL DATE_ADD()
