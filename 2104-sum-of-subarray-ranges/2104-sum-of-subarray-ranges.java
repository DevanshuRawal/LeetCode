class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        long sumMax = 0;
        long sumMin = 0;

        // Calculate sum of all subarray maximums
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i <= n; i++) {

            while (!stack.isEmpty() &&
                   (i == n || nums[stack.peek()] <= nums[i])) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;

                long count = (long)(mid - left) * (right - mid);

                sumMax += (long) nums[mid] * count;
            }

            stack.push(i);
        }

        stack.clear();

        // Calculate sum of all subarray minimums
        for (int i = 0; i <= n; i++) {

            while (!stack.isEmpty() &&
                   (i == n || nums[stack.peek()] >= nums[i])) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;

                long count = (long)(mid - left) * (right - mid);

                sumMin += (long) nums[mid] * count;
            }

            stack.push(i);
        }

        return sumMax - sumMin;
    }
}