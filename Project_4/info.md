# Project 4: Insurance Policy Manager

## Overview
This project explores **Inheritance and Polymorphism**. It models an insurance company that handles different types of insurance policies (`CarInsurance` and `HouseInsurance`) through a common abstract interface.

## Key Features
- **Abstract Base Class:** `Insurance` defines the common structure (code, surname, duration) and abstract methods.
- **Polymorphism:** `calculateCostInsurance()` is implemented differently for each subclass:
  - **Car Insurance:** Cost depends on engine cubic centimeters (cc).
  - **House Insurance:** Cost depends on square meters (sqm).
- **Heterogeneous Collection:** `InsuranceList` manages a list of mixed policy types, treating them uniformly as `Insurance` objects.

## Project Structure
- `src/Insurance.java`: Abstract parent class.
- `src/CarInsurance.java`: Subclass for car policies.
- `src/HouseInsurance.java`: Subclass for house policies.
- `src/InsuranceList.java`: Manager class to add and search policies.
- `src/Main.java`: Demonstrates adding different policies to a single list and searching for them by code.

## Usage
1. Open the project in Eclipse.
2. Run `Main.java`.
3. The program will print all insurances with their specific costs.
4. Enter an insurance code when prompted to search for a specific policy.
