# Expense Tracker Application

A Java-based desktop application for tracking personal expenses with a user-friendly GUI. Built with Java Swing and MySQL database integration.

## Features

- Add, edit, and delete expense entries
- View expenses by category and date range
- Search and filter expenses
- Persistent data storage using MySQL
- Intuitive graphical user interface
- Date-based expense tracking

## Prerequisites

- Java Development Kit (JDK) 11 or higher
- Apache Maven 3.6.0 or higher
- MySQL Server 8.0 or higher
- MySQL Connector/J (will be managed by Maven)

## Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/expense-tracker.git
   cd expense-tracker
   ```

2. **Set up the database**
   - Create a new MySQL database named `expense_tracker`
   - Update the database connection details in `src/main/resources/application.properties`
   
3. **Build the application**
   ```bash
   mvn clean install
   ```

## Running the Application

1. **Run using Maven**
   ```bash
   mvn exec:java -Dexec.mainClass="com.expense_tracker.Main"
   ```

2. **Or run the generated JAR file**
   ```bash
   java -jar target/expense-tracker-1.0-SNAPSHOT.jar
   ```

## Project Structure

```
expense-tracker/
├── pom.xml               # Maven configuration
├── src/
│   └── main/
│       └── java/com/expense_tracker/
│           ├── Main.java                 # Application entry point
│           ├── gui/                      # GUI components
│           │   └── ExpenseTrackerGUI.java
│           ├── dao/                      # Data Access Objects
│           │   └── ExpenseTrackerDAO.java
│           ├── models/                   # Data models
│           │   ├── ExpenseModel.java
│           │   └── CategoryModel.java
│           └── util/                     # Utility classes
│               └── DatabaseConnection.java
└── target/              # Compiled classes and JAR files
```

## Configuration

Create a `src/main/resources/application.properties` file with your database configuration:

```properties
# Database Configuration
jdbc.url=jdbc:mysql://localhost:3306/expense_tracker
jdbc.username=your_username
jdbc.password=your_password
```

## Dependencies

- MySQL Connector/J - Database connectivity
- JUnit - For unit testing
- Maven Compiler Plugin - For compiling Java sources
- Maven Assembly Plugin - For creating executable JAR

## Building a Standalone JAR

To create an executable JAR with all dependencies:

```bash
mvn clean compile assembly:single
```

The output JAR will be available in the `target` directory.

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Support

For support, please open an issue in the GitHub repository.
