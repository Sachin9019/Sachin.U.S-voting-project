# Sachin.U.S-voting-project
1. Project Title

Command Line Voting System

2. Project Overview

The Voting System is a simple menu-driven command-line application developed using Core Java, JDBC, and MySQL.
It allows users to add candidates, view candidates, cast votes, and view results in a structured manner.

This system demonstrates the use of Java OOP concepts, DAO design pattern, JDBC connectivity, and basic CRUD operations in a real-world scenario.

3. Objectives

* To create a menu-driven voting application using Java.
* To implement database connectivity with MySQL using JDBC.
* To provide functionality to:
* Add candidates
* View candidate list
* Cast votes
* View voting results
* To demonstrate modular programming using DTO, DAO, Service layers.

4. Features

Add Candidate: Allows the admin to add new candidates to the system.

View Candidates: Displays all candidates with their unique IDs.

Cast Vote: Users can cast votes by entering the candidate ID.

View Results: Displays the vote count of all candidates.

Menu-driven: Simple CLI interface for easy navigation.

5. System Requirements

* Java JDK 8+
* MySQL Server
* MySQL Connector/J (JDBC Driver)
* IDE (Eclipse, IntelliJ, or VS Code)
* Command-line terminal



6. Class Descriptions



6.1 DTO Layer

Candidate.java

Attributes: candidateId, name, votes

Getters and Setters

6.2 DAO Layer

CandidateDAO.java – Interface defining CRUD operations:

addCandidate(String name)

viewCandidates()

vote(int candidateId)

viewResults()

CandidateDAOImpl.java – Implements DAO interface and handles database operations using JDBC.

6.3 Service Layer

CandidateService.java – Calls DAO methods. Decouples main class from database operations.

6.4 Utility Layer

DBConnection.java – Provides JDBC connection to MySQL database.

6.5 Main Class

Main.java – Menu-driven CLI application. Handles user inputs and calls CandidateService methods.

7. Functionality / Flow of Program



Program Start – User is presented with the main menu.

===== VOTING SYSTEM =====
1. Add Candidate
2. View Candidates
3. Cast Vote
4. View Results
5. Exit


Add Candidate – User enters the candidate name; candidate is stored in DB.

View Candidates – Displays all candidates with their IDs.

Cast Vote – User enters candidate ID; vote count is updated in DB.

View Results – Shows vote count of all candidates.

Exit – Program terminates.

8. Sample Output



===== VOTING SYSTEM =====
1. Add Candidate
2. View Candidates
3. Cast Vote
4. View Results
5. Exit
Enter choice: 1
Enter candidate name: John Doe
✅ Candidate added successfully

===== VOTING SYSTEM =====
1. Add Candidate
2. View Candidates
3. Cast Vote
4. View Results
5. Exit
Enter choice: 2

ID      Name
1       John Doe
2       Jane Smith

===== VOTING SYSTEM =====
Enter choice: 3
Enter candidate ID: 1
🗳 Vote cast successfully

===== VOTING SYSTEM =====
Enter choice: 4

Name            Votes
John Doe        1
Jane Smith      0

9. Advantages



* Simple and easy to use CLI interface.
* Demonstrates modular programming and OOP concepts.
* Uses DAO pattern for database abstraction.
* Clean menu-driven interface.

10. Limitations

* No user authentication (anyone can vote multiple times).
* No GUI (Command Line only).
* Only supports a single table (candidates).

11. Future Enhancements

* Add user registration and login to restrict multiple voting.
* Add vote history for auditing.
* Include GUI interface using JavaFX/Swing.
* Generate PDF or CSV voting results.
* Support multiple elections with separate tables.

12. Technologies Used
* Technology	Purpose
* Java (JDK 8+)	Core programming language for CLI app
* JDBC	Database connectivity
* MySQL	Database storage
* Eclipse/IntelliJ	IDE for development
* Command Line	User Interface
