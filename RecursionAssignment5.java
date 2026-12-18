import java.util.Scanner;

public class RecursionTask6 {

    public static int hanoi(int n, char source, char target, char helper) {
        if (n <= 0) {
            return 0;
        }
        if (n == 1) {
            System.out.println("disk 1: " + source + " -> " + target);
            return 1;
        }

        int count = hanoi(n - 1, source, helper, target);
        System.out.println("disk " + n + ": " + source + " -> " + target);
        count++;
        count += hanoi(n - 1, helper, target, source);
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }
        int n = sc.nextInt();
        int moves = hanoi(n, 'A', 'C', 'B');
        System.out.println(moves);
        sc.close();
    }
}