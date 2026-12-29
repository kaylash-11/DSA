class Solution {
    public int romanToInt(String s) {
        int len=s.length();
        int num=0;
        for(int i=0;i<len;i++)
        {
            char ch=s.charAt(i);
            if(ch=='M') num=num+1000;
            else if(ch=='D') num=num+500;
            else if(ch=='C')
            {
                if(i+1!=len &&  s.charAt(i+1)=='D')
                {
                    num=num+400;
                    i++;
                }
                else if(i+1!=len &&  s.charAt(i+1)=='M')
                {
                    num=num+900;
                    i++;
                }
                else{
                    num=num+100;
                }
            }
            else if(ch=='L') num=num+50;
           else  if(ch=='X')
            {
                if(i+1!=len &&  s.charAt(i+1)=='L')
                {
                    num=num+40;
                    i++;
                }
                else if(i+1!=len &&  s.charAt(i+1)=='C')
                {
                    num=num+90;
                    i++;
                }
                else{
                    num=num+10;
                }
            }
           else  if(ch=='V') num=num+5;
           else 
            {
                if(i+1!=len && s.charAt(i+1)=='V')
                {
                    num=num+4;
                    i++;
                }
                else if(i+1!=len &&  s.charAt(i+1)=='X')
                {
                    num=num+9;
                    i++;
                }
                else{
                    num=num+1;
                }
            }
        }
        return num;
    }
}