class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        if(k>=n) k=k%n;
         reverse(nums,0,n-1);
        reverse(nums,0,k-1);
        reverse(nums,k,n-1);
       
        return;
    }

    public void reverse(int[] x,int start,int end)
    {
        int i=start;
        int j=end;
        while(i<=j)
        {
            int temp=x[i];
            x[i]=x[j];
            x[j]=temp;
            i++;
            j--;
        }
        return;
    }
}