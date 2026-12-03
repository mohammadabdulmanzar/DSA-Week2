import java.util.Scanner;

public class powxn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double x = sc.nextDouble();
        int n = sc.nextInt();

        double result = 1.0;
        long power = n;

        if (power < 0) {
            x = 1.0 / x;
            power = -power;
        }

        while (power > 0) {
            if (power % 2 == 1) {
                result = result * x;
            }

            x = x * x;
            power = power / 2;
        }

        System.out.println(result);

        sc.close();
    }
}