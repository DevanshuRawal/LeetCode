class Solution {
    public int secondHighest(String s) {

        int first = -1;
        int second = -1;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {

                int num = ch - '0';

                if (num > first) {
                    second = first;
                    first = num;
                }
                else if (num < first && num > second) {
                    second = num;
                }
            }
        }

        return second;
    }
}