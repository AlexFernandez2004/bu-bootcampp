import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;

import org.junit.jupiter.api.Test;

public class GradeAnalyzerTest {

    // Allowed difference when comparing double results
    private static final double DELTA = 0.001;

    // Builds an ArrayList of scores from a list of values
    private static ArrayList<Integer> scoresOf(Integer... values) {
        return new ArrayList<>(Arrays.asList(values));
    }

    @Test
    void calculateAverage_typicalScores_returnsMean() {
        ArrayList<Integer> scores = scoresOf(80, 90, 100);

        assertEquals(90.0, GradeAnalyzer.calculateAverage(scores), DELTA);
    }

    @Test
    void calculateAverage_singleScore_returnsThatScore() {
        ArrayList<Integer> scores = scoresOf(75);

        assertEquals(75.0, GradeAnalyzer.calculateAverage(scores), DELTA);
    }

    @Test
    void calculateAverage_emptyList_returnsZero() {
        ArrayList<Integer> scores = new ArrayList<>();

        assertEquals(0.0, GradeAnalyzer.calculateAverage(scores), DELTA);
    }

    @Test
    void calculateAverage_nonWholeResult_keepsDecimalPart() {
        // 85 + 90 = 175, 175 / 2 = 87.5 (integer division would give 87)
        ArrayList<Integer> scores = scoresOf(85, 90);

        assertEquals(87.5, GradeAnalyzer.calculateAverage(scores), DELTA);
    }

    @Test
    void calculateAverage_boundaryScores_returnsMidpoint() {
        ArrayList<Integer> scores = scoresOf(0, 100);

        assertEquals(50.0, GradeAnalyzer.calculateAverage(scores), DELTA);
    }

    // Additional tests (not from the module examples)

    @Test
    void calculateAverage_tenScores_returnsExactAverage() {
        // Sum = 72+85+91+64+88+77+95+58+83+90 = 803, 803 / 10 = 80.3
        ArrayList<Integer> scores = scoresOf(72, 85, 91, 64, 88, 77, 95, 58, 83, 90);

        assertEquals(80.3, GradeAnalyzer.calculateAverage(scores), DELTA);
    }

    @Test
    void calculateAverage_called_doesNotModifyList() {
        ArrayList<Integer> scores = scoresOf(70, 80, 90);

        GradeAnalyzer.calculateAverage(scores);

        assertEquals(scoresOf(70, 80, 90), scores);
    }
}
