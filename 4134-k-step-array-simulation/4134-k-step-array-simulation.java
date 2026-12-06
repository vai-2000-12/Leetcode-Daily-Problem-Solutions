class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        int temp[] = new int[n];   
        for (int j = 0; j < k; j++) {
            for (int i = 0; i < n; i++) {
                temp[i] = nums[i];                                  
                if (i > 0 && nums[i] > nums[i - 1]) temp[i]++;      
                if (i < n - 1 && nums[i] <= nums[i + 1]) temp[i]--; 
            }
     
            for (int i = 0; i < n; i++) {
                nums[i] = temp[i];
            }
        }
        return nums;
    }
}