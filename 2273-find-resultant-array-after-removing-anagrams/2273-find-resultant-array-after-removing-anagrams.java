class Solution {
    public List<String> removeAnagrams(String[] words) {

        List<String> ans = new ArrayList<>();

        ans.add(words[0]);

        for(int i = 1; i < words.length; i++) {

            if(!isAnagram(words[i], words[i-1])) {
                ans.add(words[i]);
            }
        }

        return ans;
    }

    public boolean isAnagram(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }

        int[] counts = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            counts[s1.charAt(i) - 'a']++;
            counts[s2.charAt(i) - 'a']--;
        }

        for (int count : counts) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }
}