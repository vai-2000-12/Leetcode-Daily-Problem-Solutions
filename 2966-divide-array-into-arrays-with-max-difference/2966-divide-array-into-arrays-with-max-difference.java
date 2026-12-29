class Solution {

    public int[][] divideArray(int[] nums, int k) {

        int n = nums.length;

        int[][] ans = new int[n / 3][3];

        Arrays.sort(nums);

        int index = 0;

        for(int i = 0; i < n; i += 3) {

            int[] arr = new int[3];

            arr[0] = nums[i];
            arr[1] = nums[i + 1];
            arr[2] = nums[i + 2];

            if(!checkDiffIfLessOrEqualToK(arr, k)) {
                return new int[0][0];
            }

            ans[index++] = arr;
        }

        return ans;
    }

    public boolean checkDiffIfLessOrEqualToK(int[] arr, int k) {

        int max = arr[2];
        int min = arr[0];

        return max - min <= k;
    }
}