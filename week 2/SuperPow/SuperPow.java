public class SuperPow {
    public static void main(String[] args) {

        int a = 2;
        int[] b = {1, 0};

        int result = superPow(a, b);

        System.out.println(result);
    }

    public static int superPow(int a, int[] b) {

        int result = 1;

        for (int i = 0; i < b.length; i++) {
            result = (pow(result, 10) * pow(a, b[i])) % 1337;
        }

        return result;
    }

    public static int pow(int a, int b) {

        int result = 1;
        a = a % 1337;

        while (b > 0) {

            if (b % 2 == 1) {
                result = (result * a) % 1337;
            }

            a = (a * a) % 1337;
            b = b / 2;
        }

        return result;
    }
}