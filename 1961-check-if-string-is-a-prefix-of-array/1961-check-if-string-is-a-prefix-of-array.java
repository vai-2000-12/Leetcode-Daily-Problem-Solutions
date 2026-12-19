class Solution {
    public boolean isPrefixString(String s, String[] words) {
      ArrayList<String> lst = getAllWordsOfString(s);
       StringBuilder sb = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            sb.append(words[i]);

            if (sb.toString().equals(s)) {
                return true;
            }

            if (sb.length() >= s.length()) {
                return false;
            }
        }

        return false;

    }
    public ArrayList<String> getAllWordsOfString(String s){
        String[] word = s.split("");
        ArrayList<String> lst = new ArrayList<>();

        for(String  str : word){
            lst.add(str);        
        }

        return lst;
    } 
}