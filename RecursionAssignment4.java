import java.util.Scanner;

public class RecursionTask4 {

    static class Result {
        long value;
        long calls;

        Result(long value, long calls) {
            this.value = value;
            this.calls = calls;
        }
    }

    public static Result computeG(int n, long p, long q) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        if (n == 0) {
            return new Result(p, 1);
        }
        if (n == 1) {
            return new Result(q, 1);
        }

        Result first = computeG(n - 1, p, q);
        Result second = computeG(n - 2, p, q);
        long sum = first.value + second.value;
        long totalCalls = 1 + first.calls + second.calls;
        return new Result(sum, totalCalls);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        if (!in.hasNextLong() || !in.hasNextLong() || !in.hasNextInt()) {
            in.close();
            return;
        }
        long p = in.nextLong();
        long q = in.nextLong();
        int n = in.nextInt();

        Result output = computeG(n, p, q);
        System.out.println(output.value + " (calls: " + output.calls + ")");

        in.close();
    }
}