TestCase Manager – Test Management System

📌 Project Overview

TestCase Manager is a Java-based application designed to simplify the management of software testing activities. It allows users to create, organize, search, and track test cases while monitoring their execution status.

The application provides a simple command-line interface to manage test cases and generate execution summaries.

This project demonstrates Java programming, application development, data handling, and fundamental software testing concepts.

🎯 Project Objectives

- Develop a practical application using Java.
- Understand test case management processes.
- Implement CRUD-related operations for test case records.
- Practice input validation and exception handling.
- Understand data storage and retrieval using CSV files.
- Apply basic software testing concepts.

✨ Key Features

- Add Test Cases: Create test cases with titles, descriptions, and expected results.
- View Test Cases: Display all available test cases.
- Update Test Status: Change execution status to PASS, FAIL, or NOT_EXECUTED.
- Search Test Cases: Find test cases using keywords.
- Execution Summary: View total, passed, failed, and pending test cases.
- Data Persistence: Save and retrieve test case information using CSV files.
- Input Validation: Handle empty inputs and invalid selections.

🛠️ Technologies Used

Technology| Purpose
Java| Application development
JDK 8 or later| Compilation and execution
Java Collections| Managing test case records
File Handling| Reading and writing records
CSV| Local data storage
Git| Version control
GitHub| Source code management

🧠 Java Concepts Applied

- Classes and Objects
- Methods
- Encapsulation
- ArrayList
- Loops and Conditional Statements
- Exception Handling
- File Handling
- String Manipulation

📂 Project Structure

TestCase-Manager/
│
├── src/
│   └── TestCaseManager.java
│
├── data/
│   └── test-cases.csv
│
├── docs/
│   └── manual-test-cases.md
│
└── README.md

⚙️ Installation and Execution

Prerequisites

- Java Development Kit (JDK 8 or later)
- Java-supported IDE or terminal
- Git (optional)

Steps to Run

1. Clone the repository:
   
   "git clone https://github.com/akshaya-gitt/TestCase-Manager.git"

2. Navigate to the project directory.

3. Compile the Java source file:
   
   "javac -d out src/TestCaseManager.java"

4. Run the application:
   
   "java -cp out TestCaseManager"

🧪 Testing

The application can be evaluated using different test scenarios, including:

- Adding valid test cases.
- Handling empty input fields.
- Searching for existing and non-existing test cases.
- Updating test execution status.
- Handling invalid menu selections.
- Verifying saved records after restarting the application.
- Checking execution summary calculations.

Refer to the "docs/manual-test-cases.md" file for detailed test scenarios.

📊 Expected Outcome

The application provides a simple way to maintain test case records, track execution results, and review testing progress through an execution summary.

🚀 Future Enhancements

- Database integration.
- Graphical user interface.
- User authentication and access control.
- Exportable test execution reports.
- Automated test execution integration.

👩‍💻 Author

Akshaya M R

GitHub: https://github.com/akshaya-gitt

---

⭐ If you find this project useful, feel free to explore the repository and its implementation
