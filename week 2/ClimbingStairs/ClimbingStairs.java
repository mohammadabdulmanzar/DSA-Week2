import java.util.Scanner;

public class ClimbingStairs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n <= 2) {
            System.out.println(n);
        } else {
            int first = 1;
            int second = 2;

            for (int i = 3; i <= n; i++) {
                int third = first + second;
                first = second;
                second = third;
            }

            System.out.println(second);
        }

        sc.close();
    }
}