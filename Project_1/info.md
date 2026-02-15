# Project 1: Employee Management System

## Overview
This Java project implements a basic Employee Management System focusing on **Encapsulation** and core object-oriented principles. The system allows creating `Employee` objects with various attributes and calculating their monthly income based on salary, bonuses, and family status.

## Key Features
- **Employee Data Management:** Stores name, education level, years of service, marital status, and number of children.
- **Bonus Calculation:** Dynamic logic to calculate bonuses based on:
  - Years of service
  - Marital status
  - Number of children
  - Education level (Post-graduate/PhD)
- **Salary Computation:** Computes final monthly income (Salary + Bonus).
- **Data Encapsulation:** Uses private fields with public getters and setters to protect data integrity.

## Project Structure
- `src/Employee.java`: The main entity class representing an employee. Contains all logic for data management and calculations.
- `src/TestEmployee.java`: A test driver class that creates employee instances and demonstrates the functionality.

## Usage
1. Open the project in Eclipse or any Java IDE.
2. Run `TestEmployee.java` as a Java Application.
3. The console will display employee details, calculated bonuses, and updated salaries.
