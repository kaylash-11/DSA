class Solution {
    public boolean wordPattern(String p, String s) {
        int len1=p.length()-1;
        String[] str=s.split(" ");
        int len2=str.length-1;
        if(len1!=len2) return false;
         
         HashMap<Character,String> map=new HashMap<>();
         for(int i=0;i<=len1;i++)
         {
            if(map.containsKey(p.charAt(i)))
            {
                String val1=map.get(p.charAt(i));
                if(!val1.equals(str[i])) return false;

            }
            else{
                if(map.containsValue(str[i])) return false;
                map.put(p.charAt(i),str[i]);
            }
         }
         return true;

    }
}