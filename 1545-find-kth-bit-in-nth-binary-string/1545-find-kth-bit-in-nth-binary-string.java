class Solution {
    public char findKthBit(int n, int k) {
        if (n == 1)
            return '0';

        String prev = findString(n - 1);

        String s = prev + "1" + reverse(invert(prev));

        return s.charAt(k - 1);
    }

    public String reverse(String s) {
        StringBuilder sb = new StringBuilder(s);
        String temp = sb.reverse().toString();
        return temp;
    }

    public String findString(int n) {

        if (n == 1)
            return "0";

        String prev = findString(n - 1);

        return prev + "1" + reverse(invert(prev));
    }

    public String invert(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);

            if (c == '0') {
                sb.append('1');
            } else {
                sb.append('0');
            }
        }

        return sb.toString();
    }
}