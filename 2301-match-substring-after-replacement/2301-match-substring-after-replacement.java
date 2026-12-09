class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] map = new boolean[128][128];

        // Store allowed character replacements
        for (char[] m : mappings) {
            map[m[0]][m[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        // Check every substring of length m
        for (int i = 0; i <= n - m; i++) {

            boolean valid = true;

            for (int j = 0; j < m; j++) {

                char target = sub.charAt(j);
                char current = s.charAt(i + j);

                // Characters must match or be replaceable
                if (target != current && !map[target][current]) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                return true;
            }
        }

        return false;
    }
}