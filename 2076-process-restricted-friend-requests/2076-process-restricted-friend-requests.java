class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        boolean[] result = new boolean[requests.length];

        for(int i = 0; i < requests.length; i++) {

            int[] e = requests[i];

            int u = e[0];
            int v = e[1];

            boolean[] visited = new boolean[n];

            BFS(u, visited, graph);

            boolean flag = true;

            if(!visited[v]) {

                for(int[] res : restrictions) {

                    int x = res[0];
                    int y = res[1];

                    if((visited[x] && isConnected(v, y, graph, n)) ||
                       (visited[y] && isConnected(v, x, graph, n))) {

                        flag = false;
                        break;
                    }
                }
            }

            if(flag) {
                result[i] = true;
                graph.get(u).add(v);
                graph.get(v).add(u);
            }
        }

        return result;
    }

    public void BFS(int node, boolean[] visited, ArrayList<ArrayList<Integer>> graph) {
        Queue<Integer> q = new LinkedList<>();
        q.add(node);
        visited[node] = true;

        while (!q.isEmpty()) {
            int curr = q.poll();

            for (int neigh : graph.get(curr)) {
                if (!visited[neigh]) {
                    visited[neigh] = true;
                    q.add(neigh);
                }
            }
        }
    }

    public boolean isConnected(int node, int target,
                               ArrayList<ArrayList<Integer>> graph, int n) {

        boolean[] visited = new boolean[n];

        BFS(node, visited, graph);

        return visited[target];
    }
}