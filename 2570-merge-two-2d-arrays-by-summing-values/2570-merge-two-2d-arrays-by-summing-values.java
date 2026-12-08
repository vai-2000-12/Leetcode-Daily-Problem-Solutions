class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int i = 0;
        int j = 0;
        List<int[]> lst = new ArrayList<>();

        while(i < m && j < n){
            if(nums1[i][0] == nums2[j][0]){
                lst.add(new int[]{nums1[i][0], nums1[i][1] + nums2[j][1]});
                i++; j++;          
            }else if(nums1[i][0] < nums2[j][0]){
                lst.add(nums1[i]);
                i++;
            }
            else{
                lst.add(nums2[j]);
                j++;
            }
        }

        while(i < m){
            lst.add(nums1[i]);
            i++;
        }
        while(j < n){
            lst.add(nums2[j]);
            j++;
        }
        return lst.toArray(new int[lst.size()][]);


    }
}