# Library Management System

A modular Library Management System built in Java, demonstrating Object-Oriented Programming principles, Thread Safety, SQL Database integration, and optimized resource retrieval.

## Features

*   **Object-Oriented Design**: Utilizes Inheritance and Interfaces to strictly decouple `Admin` and `Member` roles.
*   **Thread Safety**: Implements synchronization primitives to prevent race conditions during simultaneous book access by multiple users.
*   **Persistent Storage**: Integrates with **SQLite** to ensure zero data loss.
*   **Optimized Search**: Uses `HashMap` caching for O(1) book retrieval, reducing database load and lookup time.
*   **Command Line Interface (CLI)**: Interactive console-based UI for managing the library.

## Tech Stack

*   **Language**: Java 17
*   **Build Tool**: Maven
*   **Database**: SQLite
*   **Testing**: JUnit 5

## Getting Started

### Prerequisites

*   Java JDK 17 or higher
*   Maven

### Installation

1.  Clone the repository or download the source code.
2.  Navigate to the project directory:
    ```bash
    cd LibraryManagementSystem
    ```
3.  Build the project:
    ```bash
    mvn clean install
    ```

### Running the Application

To run the main application:

```bash
mvn exec:java -Dexec.mainClass="com.library.Main"
```

### Running Tests

To run the unit and concurrency tests:

```bash
mvn test
```

## Usage

### Default Admin Credentials
*   **Email**: `admin@library.com`
*   **Password**: `admin123`

### Workflows

1.  **Admin**:
    *   Login with default credentials.
    *   Add new books to the inventory.
    *   View all books.
2.  **Member**:
    *   Register a new account.
    *   Login.
    *   Search for books by ISBN.
    *   Borrow books (updates inventory in real-time).

## Project Structure

```
src/main/java/com/library/
├── Main.java           # Application Entry Point
├── model/              # Data Models (User, Book, Loan)
├── dao/                # Data Access Objects (SQL operations)
├── service/            # Business Logic & Thread Safety
└── util/               # Utilities
```
