import java.util.Scanner;

public class StudentGrades {

    //Calculates the average of an array of integer scores.
    public static double calculateAverage(int[] scores) {

        if (scores == null) { // Check if the scores array is null
            throw new IllegalArgumentException("Error: Scores array cannot be null.");
        }

        if (scores.length == 0) { // Check if the scores array is empty.
            throw new IllegalArgumentException("Error: Scores array cannot be empty.");
        }

        for (int i = 0; i < scores.length; i++) { // Check if any score in the array is less than 0 or greater than 100
            int score = scores[i];
            if (score < 0) {
                throw new IllegalArgumentException("Error: Score cannot be less than 0.");
            }
            if (score > 100) {
                throw new IllegalArgumentException("Error: Score cannot be greater than 100.\n");
            }
        }


        int sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i]; // Sum all score in an array
        }
        double average = (double) sum / scores.length; // Find average

        if (average < 40) { // Consider if score is pass or not
            throw new FailedSignificantlyException("Student average is " + average + ", which is a significant failure.");
        }

        return average;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter scores (comma-separated): ");
            String input = sc.nextLine();

            if (input.equals("")) {
                throw new IllegalArgumentException("Error: Scores array cannot be empty.");
            }

            String[] parts = input.split(",");
            int[] scores = new int[parts.length]; // New array named scores

            for (int i = 0; i < parts.length; i++) {
                scores[i] = Integer.parseInt(parts[i].trim()); // Delete space between number and comma
            }

            double avg = calculateAverage(scores);
            System.out.println("Average score: " + avg);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input: Please enter a valid number for scores. " + e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (FailedSignificantlyException e) {
            System.out.println("Significant Failure: " + e.getMessage());

        } finally {
            System.out.println("Grade calculation process concluded.");
            sc.close();
        }
    }
}