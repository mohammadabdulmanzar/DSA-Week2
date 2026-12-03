public class HammingDistance {
    public static void main(String[] args) {

        int x = 1;
        int y = 4;

        int result = hammingDistance(x, y);

        System.out.println(result);
    }

    public static int hammingDistance(int x, int y) {

        int xor = x ^ y;
        int count = 0;

        while (xor > 0) {

            if (xor % 2 == 1) {
                count++;
            }

            xor = xor / 2;
        }

        return count;
    }
}