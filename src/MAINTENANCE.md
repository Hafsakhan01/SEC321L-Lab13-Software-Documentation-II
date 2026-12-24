# LMS Project — Maintenance Guide
## 1. Project Overview
This project is a Library Management System developed using Java and Maven.
## 2. Build the Project
Run the following command to clean and build the project:
```bash
mvn clean install
```
## 3. Run Tests
Run the following command to execute unit tests:
```bash
mvn test
```
## 4. Run the Project
Run the Main class using:
```bash
java -cp target/classes com.hitms.lms.Main
```
## 5. API Documentation
Generate Javadoc using:
```bash
mvn javadoc:javadoc
```
Generated documentation is available in:
```text
target/site/apidocs/
```
## 6. Notes for Contributors
- All checked exceptions must extend Exception and carry a clear message.
- New LibraryItem subtypes must be registered in LibraryItemFactory.
- Run `mvn checkstyle:check` before opening a pull request.
- Keep comments and Javadoc updated whenever code changes.
