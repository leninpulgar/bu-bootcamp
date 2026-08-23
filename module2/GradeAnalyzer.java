import java.io.*;
import java.util.ArrayList;

public class GradeAnalyzer {

    
    public static void main(String[] args) {
        String inputFile = (args.length > 0) ? args[0] : "scores.txt";
        String outputFile = "report.txt";

        // Count total lines in the input file and lines skipped due to invalid entries
        int totalLines = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
            while (reader.readLine() != null) {
                totalLines++;
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }        

        // ArrayList<Integer> testList = new ArrayList<>(List.of(10, 20));

        // Step 1: read scores from file
        ArrayList<Integer> scores = readScores(inputFile);
        // Step 2: calculate statistics
        double average = calculateAverage(scores);
        // System.out.println("Average score: " + average);
        
        // Find high and low scores
        int high = Integer.MIN_VALUE;
        int low = Integer.MAX_VALUE;

        if (!scores.isEmpty()) {
            for (int score : scores) {
                if (score > high) high = score;
                if (score < low) low = score;
            }
        } else {
            high = 0;
            low = 0;
        }

        // Count the grade bands
        int countA = 0;
        int countB = 0;
        int countC = 0;
        int countD = 0;
        int countF = 0;

        for(int score : scores) {
            if(score >= 90) countA++;
            else if(score >= 80) countB++;
            else if(score >= 70) countC++;
            else if(score >= 60) countD++;
            else countF++;
        }


        // Step 3: write and print report
        writeReport(scores, average, high, low, totalLines, outputFile);

        // Print the report to console
        System.out.println("=== Grade Analysis Report ===");
        System.out.println("Total lines processed: " + totalLines);
        System.out.println("Invalid lines skipped: " + (totalLines - scores.size()));
        System.out.println("\n");
        System.out.println("Average score:          " + String.format("%.2f", average));
        System.out.println("Highest score:          " + high);
        System.out.println("Lowest score:           " + low);
        System.out.println("\n");
        System.out.println("Grade Distribution:");
        System.out.println("A (90-100):             " + countA);
        System.out.println("B (80-89):              " + countB);
        System.out.println("C (70-79):              " + countC);
        System.out.println("D (60-69):              " + countD);
        System.out.println("F (Below 60):           " + countF);
    }

    // Returns a list of valid scores read from the file
    public static ArrayList<Integer> readScores(String filename) {
        ArrayList<Integer> scores = new ArrayList<>();
        
        try( BufferedReader reader = new BufferedReader( new FileReader(filename) )) {

            String line;

            while( (line = reader.readLine()) != null ) {
                try{
                    String cleanedLine = line.trim();
                    if(cleanedLine.isEmpty()) continue;

                    int score = Integer.parseInt(cleanedLine);
                    scores.add(score);
                } catch(NumberFormatException e) {
                    System.out.println("Skipped invalid entry: " + line);
                }
            }

        } catch(IOException e) {
            System.out.println("Can not read file: " + e.getMessage());
        }
        return scores;
    }

    // Returns the average of a list of scores, or 0.0 if the list is empty
    public static double calculateAverage(ArrayList<Integer> scores) {
        if(scores.isEmpty()) return 0.0;

        double sum = 0.0;
        for(int score : scores) {
            sum += score;
        }
        return sum / scores.size();
    }

    // Writes and prints the report
    public static void writeReport(ArrayList<Integer> scores, double avg, int high, int low, int totalLines, String outputFile) {

        String formattedAvg = String.format("%.2f", avg);

        try(BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            writer.write("=== Grade Analysis Report ===");
            writer.newLine();
            writer.write("Total lines processed: " + totalLines);
            writer.newLine();
            writer.write("Invalid lines skipped: " + (totalLines - scores.size()));
            writer.newLine();
            writer.write("Average score: " + formattedAvg);
            writer.newLine();
            writer.newLine();
            writer.write("Highest score: " + high);
            writer.newLine();
            writer.write("Lowest score: " + low);
            writer.newLine();
            writer.newLine();

            int countA = 0;
            int countB = 0;
            int countC = 0;
            int countD = 0;
            int countF = 0;

            for(int score : scores) {
                if(score >= 90) countA++;
                else if(score >= 80) countB++;
                else if(score >= 70) countC++;
                else if(score >= 60) countD++;
                else countF++;
            }

            writer.write("Grade Distribution:");
            writer.newLine();
            writer.write("A (90-100):   " + countA);
            writer.newLine();
            writer.write("B (80-89):    " + countB);
            writer.newLine();
            writer.write("C (70-79):    " + countC);
            writer.newLine();
            writer.write("D (60-69):    " + countD);
            writer.newLine();
            writer.write("F (Below 60): " + countF);
            writer.newLine();

        } catch(IOException e) {
            System.out.println("Can not write file: " + e.getMessage());
        }
    }

}