import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Assign a unique group to every ungrouped item
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Create group and item graphs
        List<Integer>[] groupGraph = new ArrayList[m];
        List<Integer>[] itemGraph = new ArrayList[n];

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        // Build dependency graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                if (group[i] == group[prev]) {
                    itemGraph[prev].add(i);
                    itemIndegree[i]++;
                } else {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topologically sort groups
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, m);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        // Store items belonging to each group
        List<Integer>[] groupItems = new ArrayList[m];

        for (int i = 0; i < m; i++) {
            groupItems[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            groupItems[group[i]].add(i);
        }

        // Build final answer
        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {

            List<Integer> items = groupItems[g];

            List<Integer> itemOrder =
                topoSortItems(itemGraph, itemIndegree, items);

            if (itemOrder.size() != items.size()) {
                return new int[0];
            }

            for (int item : itemOrder) {
                result[index++] = item;
            }
        }

        return result;
    }

    // Topological sort for groups
    private List<Integer> topoSort(
        List<Integer>[] graph, int[] indegree, int size) {

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();

        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);

            for (int next : graph[node]) {
                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }

    // Topological sort for items inside a group
    private List<Integer> topoSortItems(
        List<Integer>[] graph, int[] indegree, List<Integer> items) {

        Queue<Integer> queue = new LinkedList<>();

        for (int item : items) {
            if (indegree[item] == 0) {
                queue.offer(item);
            }
        }

        List<Integer> order = new ArrayList<>();

        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);

            for (int next : graph[node]) {
                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}