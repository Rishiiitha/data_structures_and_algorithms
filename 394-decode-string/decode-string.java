class Solution {
    int i=0;
    public String decodeString(String s) {
        StringBuffer res=new StringBuffer();
        int n=s.length();
        while(i<n && s.charAt(i)!=']'){
            int num=0;
            while(Character.isDigit(s.charAt(i)))num=num*10+s.charAt(i++)-'0';
            if(num>0){i++;
            String sub=decodeString(s);
            while(num-->0)res.append(sub);
            i++;
            }
            while(i<n && Character.isLetter(s.charAt(i)))res.append(s.charAt(i++));
            
        }
        return res.toString();
    }
}