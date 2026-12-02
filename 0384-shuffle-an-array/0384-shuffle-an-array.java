class Solution {
    int[] arr;
    int [] nums;
    public Solution(int[] nums) {
        int n = nums.length;
        this.nums = nums.clone();
        arr = nums.clone();
    }
    
    public int[] reset() {
        int[] temp = nums.clone();
        return temp;
    }
    
    public int[] shuffle() {
        int n = arr.length;
        int[] ans = arr.clone();

        for(int i = 0; i < n; i++){
            int j = i + (int)(Math.random() * (n - i));

            int temp = ans[i];
            ans[i] = ans[j];
            ans[j] = temp;
        }
    return ans;

    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(nums);
 * int[] param_1 = obj.reset();
 * int[] param_2 = obj.shuffle();
 */