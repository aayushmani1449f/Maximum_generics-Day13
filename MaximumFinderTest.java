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

        testGenericClass();
        testMultipleParams();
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

    private static void testGenericClass() {
        MaximumFinder<Integer> intFinder = new MaximumFinder<>(10, 5, 2);
        if (!intFinder.testMaximum().equals(10)) {
            throw new RuntimeException("Test failed for Generic Class Integer");
        }

        MaximumFinder<Float> floatFinder = new MaximumFinder<>(5.2f, 10.5f, 2.1f);
        if (!floatFinder.testMaximum().equals(10.5f)) {
            throw new RuntimeException("Test failed for Generic Class Float");
        }

        MaximumFinder<String> stringFinder = new MaximumFinder<>("Apple", "Banana", "Peach");
        if (!stringFinder.testMaximum().equals("Peach")) {
            throw new RuntimeException("Test failed for Generic Class String");
        }
    }

    private static void testMultipleParams() {
        Integer result1 = MaximumFinder.testMaximum(10, 5, 2, 8, 12, 1);
        if (!result1.equals(12)) {
            throw new RuntimeException("Test failed for multiple parameters");
        }

        MaximumFinder<Float> floatFinder = new MaximumFinder<>(5.2f, 10.5f, 2.1f, 18.9f, 0.5f);
        if (!floatFinder.testMaximum().equals(18.9f)) {
            throw new RuntimeException("Test failed for multiple parameters with Generic Class");
        }
    }
}
