
class Solution {
    public int[] sortByBits(int[] arr) {
        LinkedHashMap<Integer, Integer> map = new LinkedHashMap<>();
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            int val = arr[i];
            int bitCount = Integer.bitCount(val);
            map.put(val, bitCount);
        }

        Integer[] temp = new Integer[n];

        for(int i = 0 ; i < n ; i++){
            temp[i] = arr[i];
        }

        Arrays.sort(temp, (a, b) -> {
            if (map.get(a).equals(map.get(b))) {
                return a - b;
            }

            return map.get(a) - map.get(b);
        });

        for (int i = 0; i < n; i++) {
            arr[i] = temp[i];
        }

        return arr;
    }
}
