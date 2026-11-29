# Workout-Tracker

## Project Goal
A Java command-line tool for logging swim, bike, run, and strength workouts in one place and viewing weekly stats.

## MVP Scope
- Log swim, bike, run, and strength workouts from the command line.
- Record workout dates, types, distances, and durations.
- Track strength workouts by session duration.
- Save workouts to a local CSV file and load them back.
- Display weekly workout totals per discipline.
- Validate user input and handle invalid or corrupted workout records.

## Roadmap
- [ ] Training-load and trend tracking
- [ ] Edit or delete past workouts
- [x] Personal records
- [ ] Charts of progress

## Tech Stack
- Java 17+
- Command-line interface
- Java standard library (java.time, java.nio.file, java.io, java.util)
- CSV file storage
- Git and GitHub for version control
- Manual functional and integration testing

## System Diagram
![System diagram](docs/system-diagram.png)

## Eisenhower Matrix
[Eisenhower Matrix](docs/eisenhower-matrix.pdf)

## How to Run
Requires Java 17 or newer.

```bash
git clone https://github.com/Triett32/Workout-Tracker.git
cd Workout-Tracker
javac -d out src/*.java
java -cp out Main
```

## How to Use
The application provides five menu options:
1. Log a workout: Enter the date, workout type, distance (if applicable), and duration.
2. View all workouts: Display all previously saved workouts.
3. View weekly statistics: Display workout counts, distances, and durations for the current Monday-Sunday period.
4. View personal records: Display all-time longest distances and durations for each discipline.
5. Exit: Close the application.

Workouts are automatically saved to a local workouts.csv file and persist between application sessions. The file is excluded from Git to keep personal workout data local.

## Video Walkthrough
[Watch the project walkthrough](https://youtu.be/4vFq9okAfCM)

## Testing
The application was manually tested to verify the following functionality:
- logging all four workout types
- Saving and loading workouts across application sessions
- Calculating weekly statistics
- Excluding workouts outside of the current week from weekly statistics
- Rejecting invalid dates, workout types, distances, durations, and menu inputs
- Handling missing CSV files
- Skipping corrupted CSV records
- Handling file writing failures
- Updating personal records when a record is broken
- Preserving personal records when smaller workouts are logged
- Calculating personal records across all dates
- Handling empty workout histories and missing disciplines
- Compiling and running the application from a fresh repository clone
