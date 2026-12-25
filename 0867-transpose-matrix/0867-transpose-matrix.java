class Solution {
    public int[][] transpose(int[][] matrix) {
        int r=matrix.length;
        int c=matrix[0].length;
        int[][] mat=new int[c][r];
        for(int j=0;j<matrix[0].length;j++)
        {
            for(int i=0;i<matrix.length;i++)
            {
               mat[j][i]=matrix[i][j];
            }
        }
        return mat;
    }
}