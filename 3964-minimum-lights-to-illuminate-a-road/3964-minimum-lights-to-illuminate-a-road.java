class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark the coverage of existing bulbs
        for (int i = 0; i < n; i++) {

            int v = lights[i];

            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int ans = 0;
        int coverage = 0;
        int gap = 0;

        // Calculate visibility using prefix sum
        for (int i = 0; i < n; i++) {

            coverage += diff[i];

            if (coverage == 0) {
                gap++;
            } else {
                ans += (gap + 2) / 3;
                gap = 0;
            }
        }

        // Handle the remaining uncovered positions
        ans += (gap + 2) / 3;

        return ans;
    }
}