class Solution {
    public int countConsistent(int[] nums) {
         int n = nums.length;
         int count = 0;
         for(int i = 0 ; i < n ; i++){
            for(int j = i ; j < n; j++){
                int[] arr = Arrays.copyOfRange(nums ,i , j+1);
                 if(CheckIfSubArrayConsistent(arr)){
                      count++;
                 }
            }
         }

         return count;
    }

    public boolean CheckIfSubArrayConsistent(int[] arr){
        int n = arr.length;

        // Find the min value of subarray:
        int min = Integer.MAX_VALUE;
        for(int val : arr){
            min = Math.min(val , min);
        }

        int calAnd = arr[0];

        for(int i = 1 ; i < n; i++){
            calAnd = arr[i] & calAnd;
        }
        return min == calAnd;
    }
}