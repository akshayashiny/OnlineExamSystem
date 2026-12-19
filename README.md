# Online Examination System

A desktop-based Online Examination System developed using **Java Swing and SQLite**. The application provides an interface for students to register, log in, attend examinations and view their results, along with administrative functionality for managing examinations.

## Features

### Student Module
- Student registration and login
- Secure authentication
- View available examinations
- Attend online examinations
- Submit answers
- View examination results

### Admin Module
- Admin login
- Manage examinations
- Manage questions
- Monitor examination activities
- View student results

### System Features
- Java Swing graphical user interface
- SQLite database integration
- JDBC connectivity
- File-based data management
- Automated result processing

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Java Swing | Graphical User Interface |
| SQLite | Database management |
| JDBC | Database connectivity |
| VS Code | Development environment |

## Project Structure

```text
OnlineExamSystem/
│
├── gui/
│   ├── LoginFrame.java
│   ├── RegisterFrame.java
│   ├── AdminDashboard.java
│   ├── StudentDashboard.java
│   ├── ExamFrame.java
│   └── ResultFrame.java
│
├── models/
│   ├── Admin.java
│   ├── Exam.java
│   ├── Question.java
│   ├── Result.java
│   ├── Student.java
│   └── User.java
│
├── services/
│   ├── AuthService.java
│   ├── ExamService.java
│   └── ResultService.java
│
├── utils/
│   ├── DatabaseManager.java
│   └── FileManager.java
│
├── data/
├── lib/
├── Main.java
├── README.md
├── LICENSE
└── .gitignore
```

## Prerequisites

- Java Development Kit (JDK)
- Java-compatible IDE (VS Code, IntelliJ IDEA or Eclipse)
- SQLite JDBC driver

## Installation and Setup

1. Clone the repository:

```bash
git clone https://github.com/akshayashiny/OnlineExamSystem.git
```

2. Navigate to the project directory:

```bash
cd OnlineExamSystem
```

3. Configure the SQLite JDBC library available in the `lib` directory.

4. Open the project in your preferred Java IDE.

5. Run `Main.java` to launch the application.

## Application Workflow

1. Launch the application.
2. Register as a student or log in using an existing account.
3. Access the appropriate dashboard.
4. Students can attend available examinations.
5. Submit answers to complete an examination.
6. View the calculated examination results.

## Database

The application uses SQLite for storing and managing application data. JDBC is used to establish database connectivity and perform database operations.

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.

## Author

**Akshaya Shiny**

GitHub: [@akshayashiny](https://github.com/akshayashiny)
