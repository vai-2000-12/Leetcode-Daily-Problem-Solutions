class Solution {
    public int partitionString(String s) {
         int n = s.length();
        HashSet<String> set = new HashSet<>();

        int i = 0;
        int count = 0;

        while(i < n) {
            for(int j = i; j < n; j++) {
                String sub = s.substring(i, j + 1);

                if(containsEachCharOneTime(sub)) {
                    set.add(sub);
                } else {
                    break;
                }
            }

            String last = "";

            for(String str : set) {
                if(str.length() > last.length()) {
                    last = str;
                }
            }

            i += last.length();
            count++;
            set.clear();
        }

        return count;
    }
    public boolean containsEachCharOneTime(String str){
         int n = str.length();

    TreeMap<Character, Integer> map = new TreeMap<>();

    for(char c : str.toCharArray()) {
        map.put(c, map.getOrDefault(c, 0) + 1);
    }

    for(int val : map.values()) {
        if(val > 1) {
            return false;
        }
    }

    return true;
    }
}