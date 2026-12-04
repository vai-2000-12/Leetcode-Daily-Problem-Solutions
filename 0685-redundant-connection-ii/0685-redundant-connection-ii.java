
class Solution {

    public int[] findRedundantDirectedConnection(int[][] edges) {

        int n = edges.length;

        int[] parent = new int[n + 1];

        int[] edge1 = new int[2];
        int[] edge2 = new int[2];

        int conflict = -1;

        // Check if any node has two parents
        for (int i = 0; i < n; i++) {

            int u = edges[i][0];
            int v = edges[i][1];

            if (parent[v] == 0) {
                parent[v] = u;
            } else {

                edge1 = new int[]{parent[v], v};
                edge2 = new int[]{u, v};

                conflict = i;
                break;
            }
        }

        // If two parents exist, skip the second edge
        if (conflict != -1) {

            ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

            for (int i = 0; i <= n; i++) {
                graph.add(new ArrayList<>());
            }

            for (int i = 0; i < n; i++) {

                if (i == conflict) continue;

                int u = edges[i][0];
                int v = edges[i][1];

                graph.get(u).add(v);
            }

            if (containsCycle(graph, n)) {
                return edge1;
            }

            return edge2;
        }

        // No two parents: check edges in reverse order
        for (int i = n - 1; i >= 0; i--) {

            ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

            for (int j = 0; j <= n; j++) {
                graph.add(new ArrayList<>());
            }

            for (int j = 0; j < n; j++) {

                if (i == j) continue;

                int u = edges[j][0];
                int v = edges[j][1];

                graph.get(u).add(v);
            }

            if (!containsCycle(graph, n)) {
                return edges[i];
            }
        }

        return new int[]{};
    }

    // Directed Cycle Detection
    public boolean containsCycle(ArrayList<ArrayList<Integer>> graph, int n) {

        boolean[] visited = new boolean[n + 1];
        boolean[] recStack = new boolean[n + 1];

        for (int i = 1; i <= n; i++) {

            if (!visited[i]) {

                if (isCycleUtil(i, visited, recStack, graph)) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean isCycleUtil(int node, boolean[] visited,
                               boolean[] recStack,
                               ArrayList<ArrayList<Integer>> graph) {

        visited[node] = true;
        recStack[node] = true;

        for (int v : graph.get(node)) {

            if (!visited[v]) {

                if (isCycleUtil(v, visited, recStack, graph)) {
                    return true;
                }

            } else if (recStack[v]) {
                return true;
            }
        }

        recStack[node] = false;

        return false;
    }
}
