import java.io.*;
import java.util.ArrayList;

public class GradeAnalyzer {

    // Number of non-blank lines that could not be parsed as a valid score
    private static int invalidCount = 0;

    public static void main(String[] args) {
        String inputFile = "scores.txt";
        String outputFile = "report.txt";

        // Step 1: read scores from file
        ArrayList<Integer> scores = readScores(inputFile);

        if (scores.isEmpty()) {
            System.out.println("No valid scores found in " + inputFile + ". Report will show empty statistics.");
        }

        // Step 2: calculate statistics
        double avg = calculateAverage(scores);

        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;
        for (int score : scores) {
            if (score > highest) {
                highest = score;
            }
            if (score < lowest) {
                lowest = score;
            }
        }

        // Step 3: write and print report
        writeReport(scores, avg, highest, lowest, outputFile);
    }

    // Returns a list of valid scores read from the file
    public static ArrayList<Integer> readScores(String filename) {
        ArrayList<Integer> scores = new ArrayList<>();
        invalidCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();

                if (line.isEmpty()) {
                    continue; // skip blank lines
                }

                try {
                    int score = Integer.parseInt(line);
                    if (score < 0 || score > 100) {
                        System.out.println("Warning: line " + lineNumber + " is out of range (0-100), skipping: \"" + line + "\"");
                        invalidCount++;
                    } else {
                        scores.add(score);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Warning: line " + lineNumber + " is not a valid number, skipping: \"" + line + "\"");
                    invalidCount++;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: could not find file " + filename);
        } catch (IOException e) {
            System.out.println("Error reading file " + filename + ": " + e.getMessage());
        }

        return scores;
    }

    // Returns the average of a list of scores, or 0.0 if the list is empty
    public static double calculateAverage(ArrayList<Integer> scores) {
        if (scores.isEmpty()) {
            return 0.0;
        }

        double total = 0;
        for (int score : scores) {
            total += score;
        }
        return total / scores.size();
    }

    // Writes and prints the report
    public static void writeReport(ArrayList<Integer> scores,
                                   double avg, int high, int low,
                                   String outputFile) {
        // Count the grade bands
        int countA = 0, countB = 0, countC = 0, countD = 0, countF = 0;
        for (int score : scores) {
            if (score >= 90) {
                countA++;
            } else if (score >= 80) {
                countB++;
            } else if (score >= 70) {
                countC++;
            } else if (score >= 60) {
                countD++;
            } else {
                countF++;
            }
        }

        boolean empty = scores.isEmpty();
        String highText = empty ? "N/A" : String.valueOf(high);
        String lowText = empty ? "N/A" : String.valueOf(low);

        ArrayList<String> lines = new ArrayList<>();
        lines.add("=== Grade Analysis Report ===");
        lines.add(String.format("Total scores processed: %5d", scores.size()));
        lines.add(String.format("Invalid lines skipped:  %5d", invalidCount));
        lines.add("");
        lines.add(String.format("Average score: %8.2f", avg));
        lines.add(String.format("Highest score: %8s", highText));
        lines.add(String.format("Lowest score:  %8s", lowText));
        lines.add("");
        lines.add("Grade distribution:");
        lines.add(String.format("  A (90-100):   %3d", countA));
        lines.add(String.format("  B (80-89):    %3d", countB));
        lines.add(String.format("  C (70-79):    %3d", countC));
        lines.add(String.format("  D (60-69):    %3d", countD));
        lines.add(String.format("  F (below 60): %3d", countF));

        // Print to terminal
        System.out.println();
        for (String line : lines) {
            System.out.println(line);
        }

        // Write to file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            for (String line : lines) {
                writer.write(line + System.lineSeparator());
            }
            System.out.println();
            System.out.println("Report written to " + outputFile);
        } catch (IOException e) {
            System.out.println("Error writing report to " + outputFile + ": " + e.getMessage());
        }
    }
}
