# Array Testing Assignment

A Java project demonstrating Unit Testing and Mocking using JUnit 5 and Mockito frameworks.

## Project Overview

This project implements array manipulation utilities with comprehensive test coverage:

- **ArrayFlattener** - Converts a 2D array into a 1D array
- **ArrayReversor** - Flattens and reverses a 2D array (uses dependency injection with ArrayFlattenerService)

## Technologies

- Java 21
- Maven
- JUnit 5 (v5.11.4)
- Mockito (v5.14.2)

## Project Structure

```
src/
├── main/java/edu/miu/cs/cs425/
│   ├── ArrayFlattener.java          # Flattens 2D arrays
│   ├── ArrayFlattenerService.java   # Service interface for dependency injection
│   └── ArrayReversor.java           # Reverses flattened arrays
└── test/java/edu/miu/cs/cs425/
    ├── ArrayFlattenerTest.java      # Unit tests for ArrayFlattener
    ├── ArrayFlattenerTestSuite.java # Test suite for flattener
    ├── ArrayReversorTest.java       # Unit tests with Mockito mocking
    └── ArrayReversorTestSuite.java  # Test suite for reversor
```

## Running Tests

```bash
mvn test
```

## Assignment Details

See `tasks.docx` for the full assignment requirements.
