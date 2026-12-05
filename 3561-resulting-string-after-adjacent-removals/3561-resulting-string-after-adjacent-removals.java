class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (char ch : s.toCharArray()) {

            int n = stack.length();

            if (n > 0) {
                char top = stack.charAt(n - 1);

                int diff = Math.abs(ch - top);

                // Check consecutive characters (including a and z)
                if (diff == 1 || diff == 25) {
                    stack.deleteCharAt(n - 1);
                    continue;
                }
            }

            stack.append(ch);
        }

        return stack.toString();
    }
}