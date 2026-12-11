class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) {
            return false;
        }

        // Check if s is already a subsequence of t
        int j = 0;

        for (int i = 0; i < m && j < n; i++) {
            if (s.charAt(j) == t.charAt(i)) {
                j++;
            }
        }

        if (j == n) {
            return true;
        }

        // Earliest matching positions
        int[] prefix = new int[n];
        java.util.Arrays.fill(prefix, -1);

        j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) {
                break;
            }

            prefix[i] = j;
            j++;
        }

        // Latest matching positions
        int[] suffix = new int[n];
        java.util.Arrays.fill(suffix, -1);

        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) {
                break;
            }

            suffix[i] = j;
            j--;
        }

        // Try replacing each character of s
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : prefix[i - 1];
            int right = (i == n - 1) ? m : suffix[i + 1];

            if ((i == 0 || left != -1) &&
                (i == n - 1 || right != -1) &&
                right - left > 1) {
                return true;
            }
        }

        return false;
    }
}