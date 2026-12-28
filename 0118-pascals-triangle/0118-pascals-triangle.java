class Solution {
    public List<List<Integer>> generate(int numRows) {
         List<List<Integer>>  mat=new ArrayList<>();
         for(int i=0;i<numRows;i++)
         {
            List<Integer> arr=new ArrayList<>();
            for(int j=0;j<=i;j++)
            {
               if(j==0 || j==i) arr.add(1);
               else 
               {
                int val=mat.get(i-1).get(j)+mat.get(i-1).get(j-1);
                 arr.add(val);
               }
            }
            mat.add(arr);
         }
         return mat;
    }
}