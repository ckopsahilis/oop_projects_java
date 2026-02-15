# Project 3: Film Collection Manager

## Overview
This project introduces **Collections (ArrayList)** to manage a dynamic list of films. It allows users to store, search, and analyze a collection of movies, simulating a simple database or catalog.

## Key Features
- **film Storage:** Stores film details including title, director, playing time, show date, and Oscar candidacy.
- **Advanced Filtering:**
  - Find all films that are Oscar candidates.
  - Search films shown in a specific month.
  - Search films by title.
- **Statistics:** Calculates the mean playing time of all films in the collection.
- **Console Interface:** Interactive menu-driven console (via `Main.java`) to input data and query the system.

## Project Structure
- `src/Film.java`: Data class representing a single movie.
- `src/FilmProgram.java`: Manager class containing the `ArrayList<Film>` and all logic for searching/filtering.
- `src/Main.java`: The main application loop that asks the user for input and executes queries.

## Usage
1. Open the project in Eclipse.
2. Run `Main.java`.
3. Follow the on-screen prompts to:
   - Enter film details.
   - List all films.
   - See Oscar candidates.
   - Find films by month.
   - Calculate average duration.
