import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class Task1_GradeEvaluator {

    private final Integer input;
    private final String expected;

    public Task1_GradeEvaluator(Integer input, String expected) {
        this.input = input;
        this.expected = expected;
    }

    @Parameterized.Parameters(name = "mark={0} => {1}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
                // Grade 2
                {0, "2"}, {20, "2"}, {35, "2"},
                // Grade 3
                {36, "3"}, {45, "3"}, {56, "3"},
                // Grade 4
                {57, "4"}, {65, "4"}, {70, "4"},
                // Grade 5
                {73, "5"}, {85, "5"}, {99, "5"},
                // Invalid / gaps
                {-1, "no mark result"},
                {71, "no mark result"},
                {72, "no mark result"},
                {100, "no mark result"},
                {101, "no mark result"}
        });
    }

    @Test
    public void testGradeMapping() {
        assertEquals(expected, GradeEvaluator.getMarkResult(input));
    }

    @Test(expected = NullPointerException.class)
    public void testNullInput() {
        GradeEvaluator.getMarkResult(null);
    }
}