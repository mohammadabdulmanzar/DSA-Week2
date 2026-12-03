public class CountCollisionsPolygon {
    public static void main(String[] args) {

        int n = 3;

        int result = monkeyMove(n);

        System.out.println(result);
    }

    public static int monkeyMove(int n) {

        long MOD = 1000000007;

        long total = power(2, n, MOD);

        long answer = (total - 2 + MOD) % MOD;

        return (int) answer;
    }

    public static long power(long a, long b, long mod) {

        long result = 1;

        while (b > 0) {

            if (b % 2 == 1) {
                result = (result * a) % mod;
            }

            a = (a * a) % mod;
            b = b / 2;
        }

        return result;
    }
}