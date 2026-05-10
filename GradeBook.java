/*
 * Class: CMSC203
 * Instructor: Ahmed Tarek
 * Description: GradeBook class with scores array, addScore, sum, minimum,
 *              finalScore, getScoreSize, and toString methods.
 * Due: MM/DD/YYYY
 * Platform/compiler: IntelliJ IDEA / JDK 17
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Khang Than
 */

public class GradeBook {
    private double[] scores;
    private int scoresSize;

    public GradeBook(int capacity) {
        scores = new double[capacity];
        scoresSize = 0;
    }

    public boolean addScore(double score) {
        if (scoresSize < scores.length) {
            scores[scoresSize] = score;
            scoresSize++;
            return true;
        }
        return false;
    }

    // Task #1: getScoreSize
    public int getScoreSize() {
        return scoresSize;
    }

    // Task #1: toString
    @Override
    public String toString() {
        String result = "";
        for (int i = 0; i < scoresSize; i++) {
            result += scores[i];
            if (i < scoresSize - 1) result += " ";
        }
        return result;
    }

    public double sum() {
        double total = 0;
        for (int i = 0; i < scoresSize; i++) {
            total += scores[i];
        }
        return total;
    }

    public double minimum() {
        if (scoresSize == 0) return 0;
        double smallest = scores[0];
        for (int i = 1; i < scoresSize; i++) {
            if (scores[i] < smallest) smallest = scores[i];
        }
        return smallest;
    }

    public double finalScore() {
        if (scoresSize == 0) return 0;
        else if (scoresSize == 1) return scores[0];
        else return sum() - minimum();
    }
}