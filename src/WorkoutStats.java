import java.util.ArrayList;
import java.time.LocalDate;

public class WorkoutStats {

	public void displayWeeklyStats(ArrayList<Workout> workouts) {
		LocalDate today = LocalDate.now();
		int todayNum = today.getDayOfWeek().getValue();
		LocalDate startOfWeek = today.minusDays(todayNum - 1);
		LocalDate endOfWeek = startOfWeek.plusDays(6);
		
		System.out.println("Today: " + today);
		System.out.println("Start of week: " + startOfWeek);
		System.out.println("End of week: " + endOfWeek);

		double runDistance = 0;
		int runDuration = 0;
		int runCount = 0;

		double bikeDistance = 0;
		int bikeDuration = 0;
		int bikeCount = 0;

		double swimDistance = 0;
		int swimDuration = 0;
		int swimCount = 0;

		int strengthDuration = 0;
		int strengthCount = 0;

		for (Workout workout : workouts) {
			LocalDate workoutDate = LocalDate.parse(workout.getDate());

			if (!workoutDate.isBefore(startOfWeek) && !workoutDate.isAfter(endOfWeek)) {
				if (workout.getType().trim().equalsIgnoreCase("Run")) {
					runDistance += workout.getDistance();
					runDuration += workout.getDuration();
					runCount++;
				} else if (workout.getType().trim().equalsIgnoreCase("Swim")) {
					swimDistance += workout.getDistance();
					swimDuration += workout.getDuration();
					swimCount++;
				} else if (workout.getType().trim().equalsIgnoreCase("Bike")) {
					bikeDistance += workout.getDistance();
					bikeDuration += workout.getDuration();
					bikeCount++;
				} else if (workout.getType().trim().equalsIgnoreCase("Strength")) {
					strengthDuration += workout.getDuration();
					strengthCount++;
				}
			}
		}

		System.out.println("===== Overall Weekly Statistics =====");
		System.out.println("Total workouts: " + (runCount + bikeCount + swimCount + strengthCount));
		System.out.println("Total distance: " + (runDistance + bikeDistance + swimDistance + " miles"));
		System.out.println("Total duration: " + (runDuration + bikeDuration + swimDuration + strengthDuration + " minutes"));

		System.out.println();
		
		System.out.println("===== Running Statistics =====");
		System.out.println("Total runs: " + runCount);
		System.out.println("Total distance: " + runDistance + " miles");
		System.out.println("Total duration: " + runDuration + " minutes");
		
		System.out.println();
		
		System.out.println("===== Biking Statistics =====");
                System.out.println("Total rides: " + bikeCount);
                System.out.println("Total distance: " + bikeDistance + " miles");  
                System.out.println("Total duration: " + bikeDuration + " minutes");

		System.out.println();

		System.out.println("===== Swim Statistics =====");
                System.out.println("Total swims: " + swimCount);
                System.out.println("Total distance: " + swimDistance + " miles");  
                System.out.println("Total duration: " + swimDuration + " minutes");

		System.out.println();

		System.out.println("===== Strength Statistics =====");
                System.out.println("Total sessions: " + strengthCount);  
                System.out.println("Total duration: " + strengthDuration + " minutes");
	}

	public void displayPersonalRecords(ArrayList<Workout> workouts) {
		if (workouts.isEmpty()) {
			System.out.println("No workouts found");
			return;
		}
		
		double runDistanceRecord = 0;
		int runDurationRecord = 0;
	
		double swimDistanceRecord = 0;
		int swimDurationRecord = 0;

		double bikeDistanceRecord = 0;
		int bikeDurationRecord = 0;

		int strengthDurationRecord = 0;

		for (Workout workout : workouts) {
			if (workout.getType().equalsIgnoreCase("Run")) {

				runDistanceRecord = Math.max(runDistanceRecord, workout.getDistance());

				runDurationRecord = Math.max(runDurationRecord, workout.getDuration());

			} else if (workout.getType().equalsIgnoreCase("Swim")) {

				swimDistanceRecord = Math.max(swimDistanceRecord, workout.getDistance());

				swimDurationRecord = Math.max(swimDurationRecord, workout.getDuration());

			} else if (workout.getType().equalsIgnoreCase("Bike")) {
				
				bikeDistanceRecord = Math.max(bikeDistanceRecord, workout.getDistance());

				bikeDurationRecord = Math.max(bikeDurationRecord, workout.getDuration());

			} else if (workout.getType().equalsIgnoreCase("Strength")) {
				
				strengthDurationRecord = Math.max(strengthDurationRecord, workout.getDuration());
			}
		}

		System.out.println("===== Running Personal Records =====");
		
		if (runDistanceRecord == 0 || runDurationRecord == 0) {

			System.out.println("No records yet");

		} else {

			System.out.println("Longest Distance: " + runDistanceRecord + " miles");
			System.out.println("Longest Duration: " + runDurationRecord + " minutes");
		}

		System.out.println();

		System.out.println("===== Swimming Personal Records =====");
	
		if (swimDistanceRecord == 0 || swimDurationRecord == 0) {

			System.out.println("No records yet");

		} else {

			System.out.println("Longest Distance: " + swimDistanceRecord + " miles");
			System.out.println("Longest Duration: " + swimDurationRecord + " minutes");
		}

		System.out.println();

		System.out.println("===== Biking Personal Records =====");

		if (bikeDistanceRecord == 0 || bikeDurationRecord == 0) {

			System.out.println("No records yet");

		} else {

			System.out.println("Longest Distance: " + bikeDistanceRecord + " miles");
			System.out.println("Longest Duration: " + bikeDurationRecord + " minutes");
		}

		System.out.println();

		System.out.println("===== Strength Personal Records =====");

		if (strengthDurationRecord == 0) {
			System.out.println("No records yet");
		} else {

			System.out.println("Longest Duration: " + strengthDurationRecord + " minutes");
		}
	}
}
