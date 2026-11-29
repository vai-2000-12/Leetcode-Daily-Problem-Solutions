
import java.util.*;

class Pair {
    int node;
    int w;

    public Pair(int node, int w) {
        this.node = node;
        this.w = w;
    }
}

class Solution {
    public int[] minimumCost(int n, int[][] edges, int[][] query) {

        ArrayList<ArrayList<Pair>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int w = edges[i][2];

            graph.get(u).add(new Pair(v, w));
            graph.get(v).add(new Pair(u, w));
        }

        boolean[] visited = new boolean[n];
        int[] cost = new int[n];
        int[] component = new int[n];

        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                ArrayList<Integer> nodes = new ArrayList<>();

                int ans = BFS(i, visited, graph, nodes);

                for (int node : nodes) {
                    component[node] = i;
                    cost[node] = ans;
                }
            }
        }

        int[] result = new int[query.length];

        for (int i = 0; i < query.length; i++) {

            int s = query[i][0];
            int t = query[i][1];

            if (s == t) {
                result[i] = 0;
            }
            else if (component[s] != component[t]) {
                result[i] = -1;
            }
            else {
                result[i] = cost[s];
            }
        }

        return result;
    }

    public int BFS(int node, boolean[] visited,
                   ArrayList<ArrayList<Pair>> graph,
                   ArrayList<Integer> nodes) {

        Queue<Integer> q = new LinkedList<>();
        q.add(node);
        visited[node] = true;

        int cost = -1;

        while (!q.isEmpty()) {

            int curr = q.poll();
            nodes.add(curr);

            for (Pair adj : graph.get(curr)) {

                cost = cost & adj.w;

                if (!visited[adj.node]) {
                    visited[adj.node] = true;
                    q.add(adj.node);
                }
            }
        }

        return cost;
    }
}
