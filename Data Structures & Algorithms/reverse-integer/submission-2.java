class Solution {
    public int reverse(int x) {
        boolean isNegative = x < 0;

        if (isNegative) x *= -1;

        int result = 0;

        while (x > 0) {
            if (result > Integer.MAX_VALUE / 10
                // || result < Integer.MIN_VALUE / 10
                || (result == Integer.MAX_VALUE / 10
                    && x % 10 > Integer.MAX_VALUE % 10
                // ) || (result == Integer.MIN_VALUE / 10
                    // && x % 10 < Integer.MIN_VALUE % 10
                )
            ) {
                return 0;
            }

            result = result * 10 + x % 10;

            x /= 10;
        }

        if (isNegative) {
            result *= -1;
        }

        return result;
    }
}
