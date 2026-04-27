import java.util.Arrays;

public class MaximumFinder<T extends Comparable<T>> {
    T[] elements;

    @SafeVarargs
    public MaximumFinder(T... elements) {
        this.elements = elements;
    }

    public T testMaximum() {
        return MaximumFinder.testMaximum(elements);
    }

    @SafeVarargs
    public static <T extends Comparable<T>> T testMaximum(T... elements) {
        Arrays.sort(elements);
        T max = elements[elements.length - 1];
        printMax(elements, max);
        return max;
    }

    @SafeVarargs
    public static <T> void printMax(T[] elements, T max) {
        System.out.println("Max is " + max);
    }
}
