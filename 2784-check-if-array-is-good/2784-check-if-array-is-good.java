class Solution {
    public boolean isGood(int[] nums) {

        int n = nums.length;
        int lar = max(nums);
        if (lar != n - 1) {
            return false;
        }

        return hasTwoOccurances(nums);

    }

    public int max(int[] arr) {
        int n = arr.length;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            max = Math.max(max, arr[i]);
        }

        return max;
    }

    public boolean hasTwoOccurances(int[] arr) {
        int n = arr.length;
        int largest = max(arr);

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        for (int i = 1; i <= largest; i++) {

            if (i == largest && map.getOrDefault(i, 0) != 2) {
                return false;
            } else if (i != largest && map.getOrDefault(i, 0) != 1) {
                return false;
            }
        }

        return true;
    }
}