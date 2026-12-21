# Loan Application Management System

## Project Overview

The Loan Application Management System is a Java-based application developed using Core Java and MySQL. It manages customer registration, loan applications, application reviews, and loan-related operations.
The system provides a structured approach to handling loan applications and maintaining customer and loan records in a relational database.

## Technologies Used

- **Programming Language:** Java 17
- **Database:** MySQL
- **Database Connectivity:** JDBC
- **IDE:** Visual Studio Code
- **Version Control:** Git and GitHub

## Project Features

- Customer Registration
- Search Customer by ID
- Search Customer by Name
- Search Customer by Mobile Number
- Loan Application Submission
- Search Loan Application
- Submit Loan for Review
- Review Loan Application
- Loan Eligibility and Validation
- EMI and FOIR Calculation
- Application History Management
- Loan Disbursement
- SQL Reports

## Project Structure

```text
LoanApplication/
│
├── src/
│   ├── config/
│   ├── DataAccessObject/
│   ├── model/
│   ├── service/
│   └── Main.java
│
├── lib/
├── reports/
├── .gitignore
```

## Database

The project uses MySQL to store and manage customer information, loan applications, application history, and disbursement records.

Database name: `loanapp`

## Setup Instructions

1. Install Java 17 or above.
2. Install MySQL and create the required database and tables.
3. Configure the database connection using the environment variables:
   - `DB_USERNAME`
   - `DB_PASSWORD`
4. Add the MySQL Connector/J library to the project.
5. Open the project in Visual Studio Code.
6. Run the Main.java file.

## Security

Database credentials are maintained outside the source code using environment variables to avoid exposing sensitive information in the repository.

## Author

**Komal Gurung**

B.Tech Computer Science and Engineering

## Project Purpose

Developed as part of the Newgen training assignment to practice Core Java, JDBC, MySQL, database operations, and software development concepts.
