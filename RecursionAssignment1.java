import java.util.Scanner;

public class RecursionAssignment1 {

    static class RecursionResult {
        long sum;
        long calls;

        RecursionResult(long sum, long calls) {
            this.sum = sum;
            this.calls = calls;
        }
    }

    public static RecursionResult sumDigitsBase(long n, int b) {
        if (b < 2) {
            throw new IllegalArgumentException("Base b must be >= 2");
        }
        if (n < 0) {
            RecursionResult res = sumDigitsBase(-n, b);
            return new RecursionResult(res.sum, res.calls + 1);
        }
        if (n < b) {
            return new RecursionResult(n, 1);
        }
        RecursionResult rest = sumDigitsBase(n / b, b);
        long digit = n % b;
        return new RecursionResult(rest.sum + digit, rest.calls + 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextLong()) {
            return;
        }
        long x = scanner.nextLong();

        RecursionResult base10 = sumDigitsBase(x, 10);
        System.out.println("Base 10: sum = " + base10.sum + ", calls = " + base10.calls);

        RecursionResult base2 = sumDigitsBase(x, 2);
        System.out.println("Base 2:  sum = " + base2.sum + ", calls = " + base2.calls);

        if (scanner.hasNextLong() && scanner.hasNextInt()) {
            long n = scanner.nextLong();
            int b = scanner.nextInt();
            RecursionResult custom = sumDigitsBase(n, b);
            System.out.println("Input (" + n + ", " + b + "): sum = " + custom.sum + ", calls = " + custom.calls);
        }

        scanner.close();
    }
}