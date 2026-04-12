package group18;

import java.io.*;
import java.util.*;

/**
 * this class handles saving and loading high scores.
 */
public class Score_Tracker{

    private static final String FILE = "scores.txt";
    private static final int MAX_SCORES = 5;

    /**
     * this loads the scores from disk.
     * @return a list of scores.
     */
    public static List<Integer> loadScore() {
        List<Integer> scores = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE))) {
            String line;

            while ((line = reader.readLine()) != null) {
                line = line.trim();

                try {
                    scores.add(line.isEmpty() ? 0 : Integer.parseInt(line));
                } catch (NumberFormatException e) {
                    scores.add(0);
                }
            }

        } catch (IOException e) {
            // file might not exist yet
        }

        return scores;
    }

    /**
     * this saves the score to disk.
     * @param newScore the score to save.
     */
    public static void saveScore(int newScore) {

        List<Integer> scores = loadScore();

        scores.add(newScore);

        scores.sort(Collections.reverseOrder());

        if (scores.size() > MAX_SCORES) {
            scores = scores.subList(0, MAX_SCORES);
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE))) {

            for (int score : scores) {
                writer.write(String.valueOf(score));
                writer.newLine();
            }

        } catch (IOException e) {
            // Exception
        }
    }
}
