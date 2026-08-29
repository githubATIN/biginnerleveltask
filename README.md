# Student Help Desk - Java Beginner Internship Project

## Objective

A console-based Java Student Help Desk / Support Ticket System demonstrating:

- Java fundamentals
- Classes and objects
- Encapsulation
- Enums
- ArrayList collections
- Methods and modular design
- Input validation
- Ticket creation, update, search and resolution
- Logical ticket status transitions

## Features

1. Create Ticket
2. Update Ticket
3. Resolve/Close Ticket
4. View Ticket
5. Search Tickets
6. View All Tickets
7. Exit

## Validation

The application handles:

- Empty ticket titles
- Empty descriptions
- Invalid email format
- Invalid menu choices
- Invalid category/priority choices
- Non-numeric input where a number is expected
- Non-existing ticket IDs
- Updating resolved/closed tickets
- Invalid ticket status transitions

## Project Structure

StudentHelpdesk/
├── Main.java
├── Ticket.java
├── User.java
├── TicketManager.java
├── Category.java
├── Priority.java
└── TicketStatus.java

## How to Run

Install JDK 17 or later.

Open a terminal inside the project folder:

```bash
javac *.java
java Main
```

## Suggested Test

Create:

Student: Atin Das
Email: atin@example.com
Title: Cannot login
Description: I cannot login to the student portal.
Category: TECHNICAL
Priority: HIGH

Then test:

- View ticket ID 1001
- Update ticket 1001
- Search for "login"
- Mark ticket as RESOLVED
- Close the ticket
- Try updating the closed ticket

## Concepts Demonstrated

OOP:
- Encapsulation
- Classes and objects
- Constructors
- Getters/setters
- Enums
- Separation of responsibilities

Data structure:
- ArrayList<Ticket>

Control flow:
- while loop
- switch
- if/else
- exception handling

The project is intentionally console-based because the beginner-level requirement focuses on Java fundamentals and OOP rather than databases or web frameworks.
