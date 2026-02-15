# Project 2: Loaner & Contact System

## Overview
This project demonstrates **Object Composition** by modeling a Loaner system where each `Loaner` has multiple `Contact` objects (home and work). It implements a progressive reminder system for unpaid debts.

## Key Features
- **Object Composition:** The `Loaner` class is composed of `Contact` objects, demonstrating "Has-A" relationships.
- **Flexible Contact Info:** Manages detailed address and phone information for multiple locations.
- **Smart Reminders:** A state-dependent reminder system that escalates based on the number of reminders sent:
  1. Simple message to work
  2. Simple message to home
  3. Recorded message to work
  4. Recorded message to home
  5. Final legal warning
- **Payment Processing:** Handles partial payments and full settlements, updating the remaining debt.

## Project Structure
- `src/Contact.java`: Represents contact details (Address, Town, Zip, Phone).
- `src/Loaner.java`: Represents a person with a loan, including their contact info and debt status.
- `src/Main.java`: A simulation script that creates loaners, processes payments, and triggers multiple reminders to demonstrate the logic.

## Usage
1. Open the project in Eclipse.
2. Run `Main.java`.
3. Observe the console output to see the sequence of reminders and payment receipts.
