import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. assign new group for -1
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupId++;
            }
        }
        int numGroups = groupId;

        // 2. build graphs
        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupIndegree = new int[numGroups];
        for (int i = 0; i < numGroups; i++) groupGraph.add(new ArrayList<>());

        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) itemGraph.add(new ArrayList<>());

        for (int i = 0; i < n; i++) {
            for (int pre : beforeItems.get(i)) {
                if (group[pre] == group[i]) {
                    itemGraph.get(pre).add(i);
                    itemIndegree[i]++;
                } else {
                    groupGraph.get(group[pre]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // 3. topo sort
        List<Integer> groupOrder = topo(groupGraph, groupIndegree);
        List<Integer> itemOrder = topo(itemGraph, itemIndegree);

        if (groupOrder.size() != numGroups || itemOrder.size() != n) {
            return new int[0];
        }

        // 4. group items by item topo order
        Map<Integer, List<Integer>> groupToItems = new HashMap<>();
        for (int item : itemOrder) {
            groupToItems.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        int[] ans = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            List<Integer> list = groupToItems.get(g);
            if (list == null) continue;
            for (int item : list) {
                ans[idx++] = item;
            }
        }
        return ans;
    }

    private List<Integer> topo(List<List<Integer>> graph, int[] indegree) {
        List<Integer> order = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) q.offer(i);
        }
        while (!q.isEmpty()) {
            int cur = q.poll();
            order.add(cur);
            for (int nxt : graph.get(cur)) {
                if (--indegree[nxt] == 0) {
                    q.offer(nxt);
                }
            }
        }
        return order;
    }
}