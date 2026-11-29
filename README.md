# Soccer Statistics Analyzer

A Java command-line application that allows users to organize, search, compare, and rank soccer player statistics.

## The Problem

Soccer player statistics can be spread across different sources, making it difficult to organize and compare players in one place. The goal of this project is to create a simple application where users can maintain their own database of soccer players and analyze their statistics using a command-line interface.

The Soccer Statistics Analyzer allows users to enter player information, search for players, compare statistics, and rank players based on different performance metrics.

## How It Works

The application uses a command-line menu to interact with the user. Player information is stored in an `ArrayList` while the program is running. Users can add players, view their database, search by player name or team, compare two players, and rank players by selected statistics.

Player data can be saved to a CSV file, which the application reads when it starts so that the database can persist between sessions.

### System Diagram



The diagram illustrates how user input interacts with the main menu, how player information is stored and analyzed in memory, and how the CSV file provides persistent storage.

## Features

- Add players with their name, team, appearances, goals, and assists.
- View all stored players.
- Search for players by name or team.
- Compare two players using their statistics.
- Rank players by goals, assists, or appearances.
- Rank players by goals per appearance.
- Save player information to a CSV file.
- Load saved player information when the program starts.
- Validate user input to help prevent invalid entries.

## Tech Stack

- **Language:** Java
- **Libraries:** Java standard library
  - `ArrayList` for storing players in memory
  - `Scanner` for user input
  - `File`, `FileWriter`, and `FileReader` for file operations
  - `BufferedReader` for reading saved data
  - `PrintWriter` for writing saved data
- **Data storage:** CSV file
- **External tools:** Git, GitHub, terminal, and JDK

## Project Structure

```text
soccer-statistics-analyzer/
├── src/
│   ├── Main.java
│   └── Player.java
├── data/
│   └── players.csv
├── docs/
│   └── SoccerStatisticsAnalyzer.jpg
└── README.md
```

The `data/players.csv` file is created when player information is saved. The `images/system-diagram.png` file contains the system diagram embedded above.

## Setup and Installation

### Requirements

- Java Development Kit (JDK)
- Git

### 1. Clone the repository

```bash
git clone https://github.com/mwalk22/soccer-statistics-analyzer.git
cd soccer-statistics-analyzer
```

### 2. Compile the program

```bash
javac src/*.java
```

### 3. Run the program

```bash
java -cp src Main
```

## Example Usage

When the program starts, it displays a menu similar to the following:

```text
=== Soccer Statistics Analyzer ===
1. Add player
2. View all players
3. Search players
4. Compare players
5. Rank players
6. Save players
7. Exit
Select an option:
```

### Adding a Player

Example input:

```text
Select an option: 1

Enter player name: Erling Haaland
Enter team name: Manchester City
Enter appearances: 30
Enter goals: 25
Enter assists: 5
```

Expected output:

```text
Player added successfully.
```

### Viewing Players

Example input:

```text
Select an option: 2
```

Expected output:

```text
=== Player List ===
Erling Haaland (Manchester City) - Appearances: 30, Goals: 25, Assists: 5
```

### Searching Players

Users can search by part of a player's name or team name. Searches are case-insensitive.

### Comparing Players

Users can select two players from the database and compare their appearances, goals, and assists.

### Ranking Players

Users can rank their database by goals, assists, or appearances. An additional feature allows ranking players by goals per appearance, calculated by dividing goals by appearances.

## Roadmap

- [x] Create the `Player` class
- [x] Create the command-line menu
- [x] Add players through user input
- [x] Store players in an `ArrayList`
- [x] Display all players
- [x] Save player data to CSV
- [x] Load player data from CSV
- [x] Search players by name and team
- [x] Compare two players
- [x] Rank players by goals
- [x] Rank players by assists
- [x] Rank players by appearances
- [x] Add ranking by goals per appearance
- [ ] Add additional statistics and analysis features

## Demo

Video walkthrough: [Watch the project demo](https://www.youtube.com/watch?v=HT3VzYx_jXM)

## Future Improvements

- Add additional player statistics such as clean sheets or minutes played.
- Expand player comparisons to include additional metrics.
- Improve formatting for comparisons and rankings.
- Add more analytical statistics.

