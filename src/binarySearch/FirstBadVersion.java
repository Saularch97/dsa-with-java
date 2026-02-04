package binarySearch;

public class FirstBadVersion {

    private boolean isBadVersion(int num) {
        return num % 3 == 0;
    }

    public int firstBadVersion(int n) {

        // actual badVersion 7

        // REMEMBA!!!
        // when right and left becomes the same value
        // then the first version will apear
        // 1, 2, 3, 4, 5, 6, 7, 8, 9, 10

        // Exemplo: first bad version = 7, n = 10
        // versões: 1 to 6 -> false, 7 to 10 -> true

        // Iteração 1: l = 0, r = 10 → mid = 5 → isBadVersion(5) = false → l = 6
        // Iteração 2: l = 6, r = 10 → mid = 8 → isBadVersion(8) = true → r = 7
        // Iteração 3: l = 6, r = 7 → mid = 6 → isBadVersion(6) = false → l = 7
        // Iteração 4: l = 7, r = 7 → mid = 7 → isBadVersion(7) = true → r = 6
        // Fim: l = 7, r = 6 → loop para → return 7

        int left = 0;
        int right = n;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (isBadVersion(mid))
            {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }
}
