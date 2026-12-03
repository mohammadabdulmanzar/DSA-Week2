import java.util.Scanner;

public class FibonacciNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int first = 0;
        int second = 1;

        for (int i = 0; i < n; i++) {
            int third = first + second;
            first = second;
            second = third;
        }

        System.out.println(first);

        sc.close();
    }
}