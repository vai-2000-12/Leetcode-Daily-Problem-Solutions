class Solution {
    public int maxCount(int[] banned, int n, int maxSum) {
       int m = banned.length;
       ArrayList<Integer> curr = getRange(n);

       int ans = solve(curr , maxSum , banned);
       return ans;
    }

    public ArrayList<Integer> getRange(int n){
        ArrayList<Integer> lst = new ArrayList<>();
        for(int i = 1 ; i <= n ; i++){
             lst.add(i);
        }
        return lst;
    }

    public int solve(ArrayList<Integer> curr , int maxSum , int[] banned){
        int n = curr.size();
        int count = 0;
        int sum = 0;

        for (int i = 0; i < n; i++) {
            int pickVal = curr.get(i);
            boolean found = false;

            for (int j = 0; j < banned.length; j++) {
                if (pickVal == banned[j]) {
                    found = true;
                    break;
                }
            }

            if (!found && sum + pickVal <= maxSum) {
                sum += pickVal;
                count++;
            }
        }

        return count;
    }
}