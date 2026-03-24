import java.util.Scanner;
public class Task2 {
    public static int sum(int n, Scanner sc) {
        if (n == 0)
            return 0;
        int x = sc.nextInt();
        return x + sum(n - 1, sc);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int total = sum(n, sc);
        double avg = (double) total / n;
        System.out.println(avg);
    }
}