public class MaximumFinderTest {
    public static void main(String[] args) {
        testIntegerMaxAtFirstPosition();
        testIntegerMaxAtSecondPosition();
        testIntegerMaxAtThirdPosition();

        testFloatMaxAtFirstPosition();
        testFloatMaxAtSecondPosition();
        testFloatMaxAtThirdPosition();

        testStringMaxAtFirstPosition();
        testStringMaxAtSecondPosition();
        testStringMaxAtThirdPosition();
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

    private static void testFloatMaxAtFirstPosition() {
        Float result = MaximumFinder.testMaximum(10.5f, 5.2f, 2.1f);
        if (!result.equals(10.5f)) {
            throw new RuntimeException("Test failed");
        }
    }

    private static void testFloatMaxAtSecondPosition() {
        Float result = MaximumFinder.testMaximum(5.2f, 10.5f, 2.1f);
        if (!result.equals(10.5f)) {
            throw new RuntimeException("Test failed");
        }
    }

    private static void testFloatMaxAtThirdPosition() {
        Float result = MaximumFinder.testMaximum(2.1f, 5.2f, 10.5f);
        if (!result.equals(10.5f)) {
            throw new RuntimeException("Test failed");
        }
    }

    private static void testStringMaxAtFirstPosition() {
        String result = MaximumFinder.testMaximum("Peach", "Banana", "Apple");
        if (!result.equals("Peach")) {
            throw new RuntimeException("Test failed");
        }
    }

    private static void testStringMaxAtSecondPosition() {
        String result = MaximumFinder.testMaximum("Banana", "Peach", "Apple");
        if (!result.equals("Peach")) {
            throw new RuntimeException("Test failed");
        }
    }

    private static void testStringMaxAtThirdPosition() {
        String result = MaximumFinder.testMaximum("Apple", "Banana", "Peach");
        if (!result.equals("Peach")) {
            throw new RuntimeException("Test failed");
        }
    }
}
