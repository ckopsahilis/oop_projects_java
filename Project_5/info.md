# Project 5: Teacher Management System (GUI)

## Overview
This project combines **Inheritance** with **Swing GUI (Graphical User Interface)**. It manages school teachers (Permanent and Substitute) and allows users to search for schools and view teacher salaries via a windowed application.

## Key Features
- **GUI Interaction:** Uses `JFrame`, `JPanel`, `JButton`, and `JTextField` to create a desktop window for interaction.
- **Class Hierarchy:**
  - `Teacher` (Abstract)
  - `PermanentTeacher`: Salary based on base pay, children, and cutbacks.
  - `SubstituteTeacher`: Salary based on hourly rate x hours worked.
- **School Organization:** `School` objects contain lists of teachers.
- **Event Handling:** Implements `ActionListener` to handle button clicks and perform searches in the data.

## Project Structure
- `src/Teacher.java`: Abstract base class.
- `src/PermanentTeacher.java` & `src/SubstituteTeacher.java`: Concrete implementations.
- `src/School.java`: Container for teachers.
- `src/InputFrame.java`: The Swing window class handling the UI and events.
- `src/Main.java`: Sets up the sample data and launches the GUI.

## Usage
1. Open the project in Eclipse.
2. Run `Main.java`.
3. A window named "Input Form" will appear.
4. Enter a school name (e.g., "1st Highschool Polygyros") and click **Ektypwsi**.
5. The console will display the teachers in that school and their net salaries.
