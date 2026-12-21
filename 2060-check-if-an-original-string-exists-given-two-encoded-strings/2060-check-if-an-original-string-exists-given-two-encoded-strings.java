class Solution {

    Boolean[][][] dp;
    String s1, s2;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;

        dp = new Boolean[41][41][2001];

        return solve(0, 0, 0);
    }

    private boolean solve(int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        if (dp[i][j][diff + 1000] != null) {
            return dp[i][j][diff + 1000];
        }

        boolean ans = false;

        // Process digits in s1
        if (diff <= 0 && i < s1.length() &&
            Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for (int k = i; k < s1.length() &&
                 k < i + 3 &&
                 Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (solve(k + 1, j, diff + num)) {
                    ans = true;
                    break;
                }
            }
        }

        // Process digits in s2
        if (!ans && diff >= 0 && j < s2.length() &&
            Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < s2.length() &&
                 k < j + 3 &&
                 Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (solve(i, k + 1, diff - num)) {
                    ans = true;
                    break;
                }
            }
        }

        // Match characters
        if (!ans && diff == 0 &&
            i < s1.length() && j < s2.length() &&
            Character.isLetter(s1.charAt(i)) &&
            Character.isLetter(s2.charAt(j)) &&
            s1.charAt(i) == s2.charAt(j)) {

            ans = solve(i + 1, j + 1, 0);
        }

        // Consume extra characters from s2
        if (!ans && diff > 0 && j < s2.length() &&
            Character.isLetter(s2.charAt(j))) {

            ans = solve(i, j + 1, diff - 1);
        }

        // Consume extra characters from s1
        if (!ans && diff < 0 && i < s1.length() &&
            Character.isLetter(s1.charAt(i))) {

            ans = solve(i + 1, j, diff + 1);
        }

        return dp[i][j][diff + 1000] = ans;
    }
}