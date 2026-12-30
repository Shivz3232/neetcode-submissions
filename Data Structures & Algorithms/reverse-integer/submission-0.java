class Solution {
    public int reverse(int x) {
        boolean isNegative = x < 0;

        if (isNegative) x *= -1;

        double result = 0;

        while (x > 0) {
            result = (((double) result) * 10) + ((double) x) % 10;

            if (result > Integer.MAX_VALUE) return 0;

            x /= 10;
        }

        if (isNegative) {
            result *= -1;
        }

        return (int) result;
    }
}
