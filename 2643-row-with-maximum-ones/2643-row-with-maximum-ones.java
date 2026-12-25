class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int max=Integer.MIN_VALUE;
        int sum=0;
        int row=-1;
        int[] arr=new int[2];
        for(int i=0;i<mat.length;i++)
        {
            sum=0;
            for(int j=0;j<mat[0].length;j++)
            {
                if(mat[i][j]==1)
                {
                    sum++;
                }
            }
            if(sum>max)
            {
                max=sum;
                row=i;
            }
        }
        arr[0]=row;
        arr[1]=max;
        return arr;
    }
}