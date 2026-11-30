class Solution {
    int[] parent;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // Already in the same friend group
            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            // Check all restrictions
            for (int[] r : restrictions) {
                int rx = find(r[0]);
                int ry = find(r[1]);

                if ((rx == pu && ry == pv) ||
                    (rx == pv && ry == pu)) {
                    valid = false;
                    break;
                }
            }

            // Merge groups only if request is valid
            if (valid) {
                parent[pu] = pv;
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
}