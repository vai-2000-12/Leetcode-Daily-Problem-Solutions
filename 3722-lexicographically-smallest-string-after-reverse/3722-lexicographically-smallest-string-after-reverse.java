class Solution {
    public String lexSmallest(String s) {
         int n = s.length();
        String ans = s;

        for(int k = 1; k <= n; k++) {

            String first = reverseString(s, k);

            String last = s.substring(0, n-k) + 
                          new StringBuilder(s.substring(n-k)).reverse().toString();

            if(first.compareTo(ans) < 0) {
                ans = first;
            }

            if(last.compareTo(ans) < 0) {
                ans = last;
            }
        }

        return ans;

    }
    public String reverseString(String s , int k){

     StringBuilder sb = new StringBuilder(s.substring(0, k));
     sb.reverse();

    return sb.toString() + s.substring(k);
    }
}