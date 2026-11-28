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

## Future Plans
- Training-load and trend tracking
- Edit or delete past workouts
- Track all-time longest distances and durations for running, swimming, biking, and longest session duration for strength
- Charts of progress

## Tech Stack
- Java 17+, command line
- Java standard library (java.time, java.nio.file)
- CSV file storage
- JUnit for testing

## System Diagram
![System diagram](docs/system-diagram.png)

## Eisenhower Matrix
[Eisenhower Matrix](docs/eisenhower-matrix.pdf)

## How to Run
Requires Java 17 or newer.

```
git clone https://github.com/Triett32/Workout-Tracker.git
cd Workout-Tracker
javac -d out src/*.java
java -cp out Main
```
