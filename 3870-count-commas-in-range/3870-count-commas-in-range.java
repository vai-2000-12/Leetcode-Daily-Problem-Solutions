class Solution {
    public int countCommas(int n) {
        int count = 0;

        for(int j = 1; j <= n; j++) {
            String s = Integer.toString(j);

            if(s.length() <= 3) {
                continue;
            }

            int len = s.length();

            for(int i = len - 1; i >= 0; i--) {
                if(i > 0 && (len - i) % 3 == 0) {
                    count++;
                }
            }
        }

        return count;
    }
}