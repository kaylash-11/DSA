class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> arr=new ArrayList<>();
        int m=matrix.length-1;
        int n=matrix[0].length-1;
        int fr=0,fc=0,lr=m,lc=n;
        while(fc<=lc && fr<=lr)
        {
            for(int i=fc;i<=lc;i++)
            {
                arr.add(matrix[fr][i]);
            }
            fr++;
         if(fc>lc || fr>lr) break;
            for(int i=fr;i<=lr;i++)
            {
                arr.add(matrix[i][lc]);
            }
                lc--;
        if(fc>lc || fr>lr) break;
            for(int i=lc;i>=fc;i--)
            {
                arr.add(matrix[lr][i]);
            }
                lr--;
         if(fc>lc || fr>lr) break;
            for(int i=lr;i>=fr;i--)
            {
                arr.add(matrix[i][fc]);
            }
                fc++;
        }
      return arr;

    }
}