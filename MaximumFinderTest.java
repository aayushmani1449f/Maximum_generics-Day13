public class MaximumFinderTest {
    public static void main(String[] args) {
        testIntegerMaxAtFirstPosition();
        testIntegerMaxAtSecondPosition();
        testIntegerMaxAtThirdPosition();
    }

    private static void testIntegerMaxAtFirstPosition() {
        Integer result = MaximumFinder.testMaximum(10, 5, 2);
        if (!result.equals(10)) {
            throw new RuntimeException("Test failed");
        }
    }

    private static void testIntegerMaxAtSecondPosition() {
        Integer result = MaximumFinder.testMaximum(5, 10, 2);
        if (!result.equals(10)) {
            throw new RuntimeException("Test failed");
        }
    }

    private static void testIntegerMaxAtThirdPosition() {
        Integer result = MaximumFinder.testMaximum(2, 5, 10);
        if (!result.equals(10)) {
            throw new RuntimeException("Test failed");
        }
    }
}
