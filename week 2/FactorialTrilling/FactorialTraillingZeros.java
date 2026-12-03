public class FactorialTraillingZeros {
    public static void main(String[] args) {

        int n = 25;

        int result = trailingZeroes(n);

        System.out.println(result);
    }

    public static int trailingZeroes(int n) {

        int count = 0;

        while (n >= 5) {
            n = n / 5;
            count = count + n;
        }

        return count;
    }
}