import java.util.Arrays;

public class basic {
    public static double median(int[] a) {
        if (a == null || a.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty.");
        }

        Arrays.sort(a);
        int middleIndex = a.length / 2;
        if (a.length % 2 == 0) {
            return (a[middleIndex - 1] + a[middleIndex]) / 2.0;
        } else {
            return a[middleIndex];
        }
    }

    public static void main(String[] args) {
        int[] exampleArray = {5, 2, 8, 1, 7};
        double result = basic.median(exampleArray);
        System.out.println("Median: " + result);
    }
}
