
public class CountingBits {
    public static void main(String[] args) {

        int n = 10;

        int[] result = countBits(n);

        for (int i = 0; i <= n; i++) {
            System.out.print(result[i] + " ");
        }
    }

    public static int[] countBits(int n) {

        int[] ans = new int[n + 1];

        for (int i = 0; i <= n; i++) {

            int num = i;
            int count = 0;

            while (num > 0) {

                if (num % 2 == 1) {
                    count++;
                }

                num = num / 2;
            }

            ans[i] = count;
        }

        return ans;
    }
}
