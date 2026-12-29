class Solution {
    public String longestCommonPrefix(String[] s) {
      int minlen=s[0].length();
      for(int i=0;i<s.length-1;i++)
      {
        int len1=s[i].length();
        int len2=s[i+1].length();
        int j=0;
        int min=Math.min(len1,len2);
        while(j<min)
        {
            if(s[i].charAt(j)!=s[i+1].charAt(j)) break;
            j++;
        }
        minlen=Math.min(minlen,j);
      }
      return s[0].substring(0,minlen);
    }
}