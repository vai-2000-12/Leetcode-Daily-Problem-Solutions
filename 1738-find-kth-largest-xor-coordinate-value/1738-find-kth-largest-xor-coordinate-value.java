class Solution {
    public int kthLargestValue(int[][] matrix, int k) {
        ArrayList<Integer> lst = new ArrayList<>();
        int m = matrix.length;
        int n = matrix[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                lst.add(matrix[i][j]);
            }
        }

        Collections.sort(lst);

        ArrayList<Integer> xorList = getXor(lst, matrix);

        Collections.sort(xorList, Collections.reverseOrder());

        return xorList.get(k - 1);
    }

    public ArrayList<Integer> getXor(ArrayList<Integer> lst, int[][] matrix) {
        ArrayList<Integer> curr = new ArrayList<>();
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] xor = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                xor[i][j] = matrix[i][j];

                if (i > 0) {
                    xor[i][j] ^= xor[i - 1][j];
                }

                if (j > 0) {
                    xor[i][j] ^= xor[i][j - 1];
                }

                if (i > 0 && j > 0) {
                    xor[i][j] ^= xor[i - 1][j - 1];
                }

                curr.add(xor[i][j]);
            }
        }

        return curr;
    }
}