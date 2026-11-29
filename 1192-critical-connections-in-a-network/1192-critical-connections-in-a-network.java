class Solution {

    int timer = 0;

    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {

       ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

       for(int i = 0; i < n; i++){
            graph.add(new ArrayList<>());
       }          

       for(List<Integer> e : connections){
            int u = e.get(0);
            int v = e.get(1);

            graph.get(u).add(v);
            graph.get(v).add(u);
       }

       boolean[] visited = new boolean[n];

       int[] low = new int[n];
       Arrays.fill(low, -1);

       int[] disc = new int[n];
       Arrays.fill(disc, -1);

       List<List<Integer>> ans = new ArrayList<>();

       timer = 0;

       for(int i = 0; i < n; i++){
            if(!visited[i]){
                DFS(i, -1, low, disc, visited, graph, ans);
            }
       }

       return ans;
    }

    public void DFS(int u, int parent, int[] low, int[] disc,
                    boolean[] visited, ArrayList<ArrayList<Integer>> graph,
                    List<List<Integer>> ans){

        visited[u] = true;

        disc[u] = low[u] = timer++;

        for(int v : graph.get(u)){

            if(v == parent){
                continue;
            }

            if(!visited[v]){

                DFS(v, u, low, disc, visited, graph, ans);

                low[u] = Math.min(low[u], low[v]);

                if(low[v] > disc[u]){
                    ans.add(Arrays.asList(u, v));
                }

            } else {

                low[u] = Math.min(low[u], disc[v]);

            }
        }
    }
}