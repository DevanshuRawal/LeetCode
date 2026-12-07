class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int count = 0;

        char[] arr = hamsters.toCharArray();

        for (int i = 0; i < n; i++) {

            if (arr[i] != 'H') {
                continue;
            }

            // Already has a bucket on the left
            if (i > 0 && arr[i - 1] == 'B') {
                continue;
            }

            // Prefer placing a bucket on the right
            if (i + 1 < n && arr[i + 1] == '.') {
                arr[i + 1] = 'B';
                count++;
            }

            // Otherwise, place a bucket on the left
            else if (i > 0 && arr[i - 1] == '.') {
                arr[i - 1] = 'B';
                count++;
            }

            // No available position
            else {
                return -1;
            }
        }

        return count;
    }
}