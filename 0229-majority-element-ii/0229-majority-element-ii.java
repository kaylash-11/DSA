class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n=nums.length;
        ArrayList<Integer> arr=new ArrayList<>();
        Arrays.sort(nums);
        int i=0;
        int j=0;
        int count=0;
        while(j!=n){
            if(nums[i]==nums[j]){
                count++;
                j++;
            }
            else{
                if(count>n/3){
                    arr.add(nums[i]);
                }
                i=j;
                count=0;
            }
            if(j==n && count>n/3){
                arr.add(nums[i]);
            }
        }
      return arr;
    }
}