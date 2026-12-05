import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

public class GradeAnalyzerTest {

    @Test
    void testNormalInput() {
        ArrayList<Integer> scores =
                new ArrayList<>(Arrays.asList(80, 90, 100));

        assertEquals(90.0,
                GradeAnalyzer.calculateAverage(scores));
    }

    @Test
    void testEmptyList() {
        ArrayList<Integer> scores = new ArrayList<>();

        assertEquals(0.0,
                GradeAnalyzer.calculateAverage(scores));
    }

    @Test
    void testSingleItem() {
        ArrayList<Integer> scores =
                new ArrayList<>(Arrays.asList(75));

        assertEquals(75.0,
                GradeAnalyzer.calculateAverage(scores));
    }

    @Test
    void testAllSameValue() {
        ArrayList<Integer> scores =
                new ArrayList<>(Arrays.asList(50, 50, 50, 50));

        assertEquals(50.0,
                GradeAnalyzer.calculateAverage(scores));
    }

    @Test
    void testLargeValues() {
        ArrayList<Integer> scores =
                new ArrayList<>(Arrays.asList(
                        Integer.MAX_VALUE,
                        Integer.MAX_VALUE));

        assertEquals((double) Integer.MAX_VALUE,
                GradeAnalyzer.calculateAverage(scores));
    }
}