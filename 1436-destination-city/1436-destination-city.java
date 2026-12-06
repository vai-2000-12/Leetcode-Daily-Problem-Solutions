class Solution {

    public String destCity(List<List<String>> paths) {

        int v = paths.size();

        HashSet<String> visited = new HashSet<>();

        for(int i = 0; i < v; i++) {
            String city = paths.get(i).get(0);

            if(!visited.contains(city)) {
                String ans = DFS(city, visited, paths);

                if(ans != null) {
                    return ans;
                }
            }
        }

        return "";
    }

    public String DFS(String node, HashSet<String> visited,
                      List<List<String>> paths) {

        visited.add(node);

        Queue<String> q = new LinkedList<>();
        q.add(node);

        while(!q.isEmpty()) {

            String curr = q.poll();

            boolean found = false;

            for(List<String> path : paths) {

                if(path.get(0).equals(curr)) {

                    String next = path.get(1);

                    if(!visited.contains(next)) {
                        visited.add(next);
                        q.add(next);
                    }

                    found = true;
                }
            }

            if(!found) {
                return curr;
            }
        }

        return null;
    }
}