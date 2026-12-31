class Solution {
    public boolean isIsomorphic(String s, String t) {
     int len1=s.length()-1;
     int len2=t.length()-1;
     if(len1!=len2) return false;
     HashMap<Character,Character> map1=new HashMap<>();
     HashMap<Character,Character> map2=new HashMap<>();
     for(int i=0;i<=len1;i++)
     {
        if(map1.containsKey(s.charAt(i)))
        {
            char fetch=map1.get(s.charAt(i));
            if(fetch!=t.charAt(i)) return false;
        }
        else{
            map1.put(s.charAt(i),t.charAt(i));
        }
     }
      for(int i=0;i<=len1;i++)
     {
        if(map2.containsKey(t.charAt(i)))
        {
            char fetch=map2.get(t.charAt(i));
            if(fetch!=s.charAt(i)) return false;
        }
        else{
            map2.put(t.charAt(i),s.charAt(i));
        }
     }
     return true;
 
    }
}