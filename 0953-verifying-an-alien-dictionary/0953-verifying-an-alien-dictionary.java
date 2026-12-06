import java.util.*;

class TrieNode {
    TrieNode[] child;
    ArrayList<Integer> indices;

    public TrieNode() {
        child = new TrieNode[26];
        indices = new ArrayList<>();
    }
}

class Solution {

    TrieNode root;

    public Solution() {
        root = new TrieNode();
    }

    public boolean isAlienSorted(String[] words, String order) {

        root = new TrieNode();

        int[] rank = new int[26];

        for(int i = 0; i < 26; i++) {
            rank[order.charAt(i) - 'a'] = i;
        }

        for(int i = 0; i < words.length; i++) {
            insert(words[i], i);
        }

        ArrayList<Integer> list = new ArrayList<>();

        dfs(root, list, rank);

        for(int i = 0; i < list.size(); i++) {
            if(list.get(i) != i) {
                return false;
            }
        }

        return true;
    }

    public void insert(String s, int index) {

        TrieNode curr = root;

        for(int i = 0; i < s.length(); i++) {

            int indx = s.charAt(i) - 'a';

            if(curr.child[indx] == null) {
                curr.child[indx] = new TrieNode();
            }

            curr = curr.child[indx];
        }

        curr.indices.add(index);
    }

    public void dfs(TrieNode root, ArrayList<Integer> list, int[] rank) {

        for(int idx : root.indices) {
            list.add(idx);
        }

        for(int i = 0; i < 26; i++) {

            for(int j = 0; j < 26; j++) {

                if(rank[j] == i && root.child[j] != null) {
                    dfs(root.child[j], list, rank);
                }
            }
        }
    }
}