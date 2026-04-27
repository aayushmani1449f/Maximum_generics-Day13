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
        return elements[elements.length - 1];
    }
}
