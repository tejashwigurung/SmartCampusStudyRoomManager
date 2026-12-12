# Smart Campus Study Room Manager

A JavaFX desktop application for managing campus study room availability and reservations through an interactive graphical user interface.

**Developer:** Tejashwi Gurung  
**Institution:** Wentworth Institute of Technology  
**Course:** COMP 1050 – Computer Science II  
**Instructor:** Dr. Clifton Paul Robinson  
**Semester:** Fall 2026  
**Project Type:** Individual Academic Project

## Project Overview

Finding an available study room on campus can be inconvenient, particularly during busy academic periods. The Campus Study Room Manager was developed to provide a simple and organized way for students to check room availability, reserve study spaces, and monitor reservation durations.

The application simulates four campus study rooms with different seating capacities. It combines foundational programming concepts with object-oriented design, graphical user interfaces, and event-driven programming to address a practical campus-related problem.

## Application Preview

### Initial Interface

![Initial Interface](screenshots/application-preview.png)

The initial interface displays all four study rooms, their capacities, availability, and reservation controls.

### Active Reservations

![Active Reservations](screenshots/active-reservations.png)

The application displays active reservations, student names, remaining reservation times, and available study rooms.

## Key Features

- Display study room availability and seating capacity.
- Reserve study rooms using student names.
- Validate student input before confirming reservations.
- Select reservation durations of 15, 30, 45, or 60 minutes.
- Display real-time reservation countdowns.
- Prevent reservations of already reserved rooms.
- Release study rooms manually or automatically upon expiration.
- Display notifications when study rooms become available.
- Provide color-coded availability indicators.

## Study Room Configuration

| Study Room | Seating Capacity |
|------------|------------------|
| Room 101   | 5 students       |
| Room 102   | 5 students       |
| Room 103   | 10 students      |
| Room 104   | 10 students      |

## Technologies and Tools

- **Java 21** – Core programming language
- **JavaFX** – Graphical user interface
- **Maven** – Dependency and project management
- **IntelliJ IDEA** – Development environment
- **Git and GitHub** – Version control and project management

## Program Design

The application follows an object-oriented design that separates room information, reservation management, and graphical user interface functionality into individual classes.

| Class | Responsibility |
|-------|----------------|
| `StudyRoom` | Stores room information, student names, reservation status, and remaining reservation time. |
| `StudyRoomManager` | Manages the collection of study rooms and coordinates reservation timer updates. |
| `StudyRoomApplication` | Creates the graphical interface, handles user interactions, and updates room availability. |
| `Launcher` | Serves as the entry point for launching the application. |

This structure improves code readability, organization, and maintainability while allowing future features to be added more easily.

## Programming Concepts Applied

### Computer Science I

- **Variables and Data Types:** Store room capacity, student names, reservation status, and remaining time.
- **Arithmetic Expressions:** Convert reservation durations into seconds and calculate remaining time.
- **Control Flow and Conditional Statements:** Check room availability, validate user input, and determine when reservations expire.
- **Loops:** Process multiple study rooms and organize interface components.
- **Methods:** Separate reservation, release, and timer operations into reusable blocks of code.

### Computer Science II

- **Classes and Objects:** Represent individual study rooms and organize application functionality.
- **Encapsulation:** Protect room information using private fields and controlled access through public methods.
- **Inheritance and Method Overriding:** Extend the JavaFX Application class and override the start() method to initialize the graphical interface.
- **Collections and Generics:** Manage multiple study room objects using ArrayList and provide type-safe collections and interface controls.
- **Recursion:** Update reservation timers by recursively processing the collection of study rooms.
- **Event-Driven Programming:** Respond to reservation buttons, release buttons, and scheduled timer events.
- **JavaFX:** Develop an interactive graphical interface using layout containers, labels, buttons, text fields, selection controls, and alerts.

## Implementation

The application maintains the reservation status of each study room independently. When a student reserves an available room, the selected duration is converted into seconds and the countdown begins.

A JavaFX Timeline triggers timer updates every second. When a reservation expires, the room automatically becomes available and the graphical interface updates accordingly.

The separation of room management and interface functionality helps keep the program organized and reduces unnecessary code repetition.

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 21
- IntelliJ IDEA
- Maven support

JavaFX dependencies are configured in the project's pom.xml file.

### Running the Application

1. Clone or download this GitHub repository.
2. Open the project in IntelliJ IDEA.
3. Configure the project SDK to Java 21.
4. Allow Maven to download the required dependencies.
5. Locate and open Launcher.java.
6. Run the Launcher class to start the application.

## How to Use

1. Choose an available study room.
2. Enter a student name.
3. Select the preferred reservation duration.
4. Click the Reserve Room button.
5. Monitor the remaining reservation time.
6. Click Release Room to end the reservation manually, or wait for the reservation to expire automatically.

## Limitations and Future Improvements

The current application is a standalone desktop simulation. Reservation information is stored temporarily during program execution and is not connected to an actual campus reservation system.

Potential future improvements include:

- Reservation history and permanent data storage.
- Study room recommendations based on group size.
- Advance reservation scheduling.
- Student authentication.
- Integration with a campus-wide reservation system.

## Project Documentation

The final project report provides a detailed overview of the program design, implementation, programming concepts, development challenges, and application functionality.

[View Final Project Report (PDF)](docs/Final_Project_Report.pdf)

## Author

Tejashwi Gurung  
Data Science Student  
Wentworth Institute of Technology

Developed as an individual final project for COMP 1050 – Computer Science II, Fall 2026.
