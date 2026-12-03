public class NumberOfDigitOne {
    public static void main(String[] args) {

        int n = 13;

        int result = countDigitOne(n);

        System.out.println(result);
    }

    public static int countDigitOne(int n) {

        int count = 0;

        for (long i = 1; i <= n; i *= 10) {

            long divider = i * 10;

            long quotient = n / divider;
            long remainder = n % divider;

            count += quotient * i;

            if (remainder >= i) {
                count += Math.min(remainder - i + 1, i);
            }
        }

        return count;
    }
}