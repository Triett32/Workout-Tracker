import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.FileReader;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.nio.file.Files;
import java.nio.file.Path;

public class WorkoutStorage {

	public boolean saveWorkout(Workout w) {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter("workouts.csv", true))) {
			bw.write(w.getDate() + "," + w.getType() + "," + w.getDistance() + "," + w.getDuration());
			bw.newLine();
		} catch (IOException e) {
			System.out.println("Could not save workout");
			return false;
		}
		return true;	
	}

	public ArrayList<Workout> loadWorkouts() {
		ArrayList<Workout> workouts = new ArrayList<>();

		if (Files.notExists(Path.of("workouts.csv"))) {
			return workouts;
		}

		try (BufferedReader br = new BufferedReader(new FileReader("workouts.csv"))) {
			String s;
			while ((s = br.readLine()) != null) {
				String[] str = s.split(",", -1);

				if (str.length != 4) {
					System.out.println("An invalid workout was skipped");
					continue;
				}

				try {
					String date = str[0];
					LocalDate.parse(date);

					String type = str[1].trim();

					if (!(type.equalsIgnoreCase("Run") || type.equalsIgnoreCase("Bike") || type.equalsIgnoreCase("Swim") || type.equalsIgnoreCase("Strength"))) {
						System.out.println("An invalid workout was skipped");
						continue;
					}

					double distance = Double.parseDouble(str[2]);

					if (type.equalsIgnoreCase("Strength")) {
						if (distance != 0) {
							System.out.println("An invalid workout was skipped");
							continue;
						}
					} else {
						if (!Double.isFinite(distance) || distance <= 0) {
							System.out.println("An invalid workout was skipped");
							continue;
						}
					}	
						
					int duration = Integer.parseInt(str[3]);
					
					if (duration <= 0) {
						System.out.println("An invalid workout was skipped");
						continue;
					}

					workouts.add(new Workout(date, type, distance, duration));

				} catch (NumberFormatException | DateTimeParseException e) {
					System.out.println("An invalid workout was skipped");
				}
			}
		} catch (IOException e) {
			System.out.println("Could not load workouts");
		}
		return workouts;
	}	
}
