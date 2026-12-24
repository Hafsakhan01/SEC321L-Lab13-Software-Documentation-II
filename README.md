
# SEC321L Lab 13 - Software Documentation II

## Lab Title
Software Documentation II: Code Comments & Maintenance Docs

## Objectives
- Audit inline comments and Javadoc for accuracy.
- Identify and correct outdated or misleading comments.
- Create a maintenance guide for future developers.
- Regenerate API documentation using Maven.

## Tools Used
- Java JDK 17
- Visual Studio Code
- Apache Maven
- Git and GitHub

## Project
Library Management System

## Files Updated
- LibraryService.java
- BookUnavailableException.java
- FineCalculator.java

## Documentation Files
- AUDIT_LOG.md
- MAINTENANCE.md

## Generate API Documentation
Run the following command:

mvn javadoc:javadoc

## Output
Generated HTML API documentation is available in:

target/reports/apidocs/index.html

## Build and Test
mvn clean install

mvn test
