import java.util.Scanner;

public class RecursionTask3 {

    static class ModPowResult {
        long value;
        long calls;

        ModPowResult(long value, long calls) {
            this.value = value;
            this.calls = calls;
        }
    }

    public static ModPowResult modPowLinear(long a, long n, long m) {
        if (m <= 0) {
            throw new IllegalArgumentException("Modulus m must be > 0");
        }
        if (n < 0) {
            throw new IllegalArgumentException("Exponent n must be >= 0");
        }
        if (m == 1) {
            return new ModPowResult(0, 1);
        }
        if (n == 0) {
            return new ModPowResult(1 % m, 1);
        }

        long base = ((a % m) + m) % m;
        ModPowResult prev = modPowLinear(base, n - 1, m);
        long value = (base * prev.value) % m;
        return new ModPowResult(value, prev.calls + 1);
    }

    public static ModPowResult modPowFast(long a, long n, long m) {
        if (m <= 0) {
            throw new IllegalArgumentException("Modulus m must be > 0");
        }
        if (n < 0) {
            throw new IllegalArgumentException("Exponent n must be >= 0");
        }
        if (m == 1) {
            return new ModPowResult(0, 1);
        }
        if (n == 0) {
            return new ModPowResult(1 % m, 1);
        }

        long base = ((a % m) + m) % m;
        ModPowResult half = modPowFast(base, n / 2, m);
        long squared = (half.value * half.value) % m;
        long value = (n % 2 == 1) ? (squared * base) % m : squared;
        return new ModPowResult(value, half.calls + 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextLong()) {
            scanner.close();
            return;
        }
        long a = scanner.nextLong();
        if (!scanner.hasNextLong()) {
            scanner.close();
            return;
        }
        long n = scanner.nextLong();
        if (!scanner.hasNextLong()) {
            scanner.close();
            return;
        }
        long m = scanner.nextLong();

        ModPowResult linear = modPowLinear(a, n, m);
        ModPowResult fast = modPowFast(a, n, m);

        System.out.println("Linear: value = " + linear.value + ", calls = " + linear.calls);
        System.out.println("Fast:   value = " + fast.value + ", calls = " + fast.calls);

        scanner.close();
    }
}