Student Record Management System

Overview
This application is a console-based Student Record Management System developed for the Data Structures and Algorithms (ICT 143-2) course at Uva Wellassa University of Sri Lanka. It is designed to demonstrate the practical application of various data structures in managing student information efficiently.

Features
Student Registration: Automatically assigns a unique ID to each new student entry.
Efficient Data Management: Supports adding, searching, updating, and deleting student records.
Data Structure Demonstration: Uses multiple structures to handle data in different ways, ensuring organizational efficiency.

Data Structures Implementation
To optimize performance and meet assignment requirements, this system utilizes four distinct data structures:
ArrayList: Acts as the primary storage mechanism to maintain the complete list of student records.
Stack: Tracks recently added students to monitor the latest registration activity.
Queue: Manages students in the order they were registered.
Binary Search Tree (BST): Organizes records by ID, significantly improving search efficiency.

System Requirements
Java Development Kit (JDK): Ensure you have the latest JDK installed.

How to Run
Clone the repository:
    git clone https://github.com/Raveesha83/Assignment-Data-Structures-and-Algorithms-.git
Compile the code:
    javac StudentManager.java
Run the application:
    java StudentManager

Challenges and Learnings
Data Consistency: Ensuring all four data structures are updated simultaneously whenever a record is modified.
Robustness: Implementing try-catch blocks to handle invalid user inputs, preventing runtime crashes.

License
This project is for academic purposes at Uva Wellassa University of Sri Lanka.
