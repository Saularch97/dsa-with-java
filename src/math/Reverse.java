package math;

class Reverse {
    public static int reverse(int x) {
        int reversed = 0;

        while (x != 0) {
            int digit = x % 10;
            x = x / 10;
            // last digits, it can be obtained by making modulo of max and min values
            if (reversed > Integer.MAX_VALUE / 10 || reversed == Integer.MAX_VALUE && digit > 7) {
                return 0;
            }

            if (reversed < Integer.MIN_VALUE / 10 || reversed == Integer.MIN_VALUE && digit < -8) {
                return 0;
            }

            reversed = (reversed * 10) + digit;
        }

        return reversed;
    }
}