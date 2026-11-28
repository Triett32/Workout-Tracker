import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Main {
	public static void main(String[] args) {
		System.out.println("Welcome to Workout Tracker!");

		WorkoutStorage storage = new WorkoutStorage();

		WorkoutStats stats = new WorkoutStats();

		Scanner scanner = new Scanner(System.in);

		int choice = 0;
		
		do {

			System.out.println("1. Log a workout");
			System.out.println("2. View all workouts");
			System.out.println("3. View weekly statistics");
			System.out.println("4. View personal records");
			System.out.println("5. Exit");

			System.out.print("Enter your choice: ");
			
			if (!scanner.hasNextInt()) {
				System.out.println("Invalid menu choice. Please enter a number 1-5.");
				scanner.nextLine();
				continue;
			}

			choice = scanner.nextInt();
			scanner.nextLine();

			switch (choice) {
				case 1 -> {
					System.out.print("Date (YYYY-MM-DD): ");
					String date = scanner.nextLine();

					try {
						LocalDate.parse(date);
					} catch (DateTimeParseException e) {
						System.out.println("Invalid date. Please use YYYY-MM-DD");
						continue;
					}

					System.out.print("Workout type (Run/Bike/Swim/Strength): ");
					String type = scanner.nextLine();
					type = type.trim();

					if (!(type.equalsIgnoreCase("Run") || type.equalsIgnoreCase("Swim") || type.equalsIgnoreCase("Bike") || type.equalsIgnoreCase("Strength"))) {
						System.out.println("Invalid workout type");
						continue;
					}

					double distance = 0.0;

					if (!type.equalsIgnoreCase("Strength")) {

						System.out.print("Distance (miles): ");

						if (!scanner.hasNextDouble()) {
							System.out.println("Invalid distance");
							scanner.nextLine();
							continue;
						}

						distance = scanner.nextDouble();
						scanner.nextLine();

						if (!Double.isFinite(distance) || distance <= 0) {
							System.out.println("Invalid Distance");
							continue;
						}
					}

					System.out.print("Duration (minutes): ");

					if (!scanner.hasNextInt()) {
						System.out.println("Invalid duration");
						scanner.nextLine();
						continue;
					}

					int duration = scanner.nextInt();
					scanner.nextLine();

					if (duration <= 0) {
						System.out.println("Duration must be positive");
						continue;
					}					

					if (storage.saveWorkout(new Workout(date, type, distance, duration))) {
						System.out.println("Workout saved");
					}
				}

				case 2 -> {
					ArrayList<Workout> workouts = storage.loadWorkouts();
					
					if (workouts.isEmpty()) {
						System.out.println("No workouts found");
					} else {
						for (Workout workout : workouts) {
							workout.displayWorkout();
							System.out.println();
						}
					}
				}

				case 3 -> {
					ArrayList<Workout> workouts = storage.loadWorkouts();
					stats.displayWeeklyStats(workouts);
				}

				case 4 -> {
					ArrayList<Workout> workouts = storage.loadWorkouts();
					stats.displayPersonalRecords(workouts);
				}

				case 5 -> System.out.println("Exiting...");

				default -> System.out.println("Not a choice");
			}
		} while (choice != 5);

		scanner.close();
	}
}
