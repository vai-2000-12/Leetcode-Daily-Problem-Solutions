class Solution {
    int[]w;
    public Solution(int[] w) {
       this.w = w;
    }
    
    public int pickIndex() {
       int n = w.length;
    int sum = 0;

    for(int val : w){
        sum += val;
    }

    int j = (int)(Math.random() * sum);

    for(int i = 0; i < n; i++){
        if(j < w[i]){
            return i;
        }
        j -= w[i];
    }

    return -1;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(w);
 * int param_1 = obj.pickIndex();
 */