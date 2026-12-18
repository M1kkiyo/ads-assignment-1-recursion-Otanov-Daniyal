import java.util.Scanner;

public class RecursionTask7V5 {

    static class ClimbResult {
        long ways;
        long calls;

        ClimbResult(long ways, long calls) {
            this.ways = ways;
            this.calls = calls;
        }
    }

    public static ClimbResult countWays(int n) {
        if (n < 0) {
            return new ClimbResult(0, 1);
        }
        if (n == 0) {
            return new ClimbResult(1, 1);
        }

        ClimbResult step1 = countWays(n - 1);
        ClimbResult step2 = countWays(n - 2);
        ClimbResult step3 = countWays(n - 3);

        long ways = step1.ways + step2.ways + step3.ways;
        long calls = 1 + step1.calls + step2.calls + step3.calls;
        return new ClimbResult(ways, calls);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }
        int n = scanner.nextInt();

        ClimbResult res = countWays(n);
        System.out.println(res.ways + " (calls: " + res.calls + ")");

        scanner.close();
    }
}