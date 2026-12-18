import java.util.Scanner;

public class RecursionTask2 {

    static class MaxResult {
        long max;
        long calls;

        MaxResult(long max, long calls) {
            this.max = max;
            this.calls = calls;
        }
    }

    public static MaxResult maxArray(long[] arr, int index) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }
        if (index == arr.length - 1) {
            return new MaxResult(arr[index], 1);
        }
        MaxResult rest = maxArray(arr, index + 1);
        long maxVal = arr[index] > rest.max ? arr[index] : rest.max;
        return new MaxResult(maxVal, rest.calls + 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            return;
        }
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Array must be non-empty");
            return;
        }
        long[] arr = new long[n];
        for (int i = 0; i < n; i++) {
            if (!scanner.hasNextLong()) {
                return;
            }
            arr[i] = scanner.nextLong();
        }

        MaxResult result = maxArray(arr, 0);
        System.out.println("Max: " + result.max + ", calls: " + result.calls);

        scanner.close();
    }
}