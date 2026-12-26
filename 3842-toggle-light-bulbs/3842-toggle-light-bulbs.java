import java.util.*;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        boolean[] on = new boolean[101];

        // Toggle bulb states
        for (int bulb : bulbs) {
            on[bulb] = !on[bulb];
        }

        List<Integer> result = new ArrayList<>();

        // Collect bulbs that are ON
        for (int i = 1; i <= 100; i++) {
            if (on[i]) {
                result.add(i);
            }
        }

        return result;
    }
}