class Solution {
    public String decode(String s,int[] ind){
        StringBuffer res=new StringBuffer();
        int i=ind[0];
        int n=s.length();
        while(i<n){
            int num=0;
            while(Character.isDigit(s.charAt(i)))num=num*10+s.charAt(i++)-'0';
            StringBuffer sub=new StringBuffer();
            if(s.charAt(i)=='[')i++;
            while(i<n && Character.isLetter(s.charAt(i)))sub.append(s.charAt(i++));
            if(i<n && Character.isDigit(s.charAt(i))){ind[0]=i;sub.append(decode(s,ind));i=ind[0];}
            if(num==0){
                ind[0]=i;
                res.append(sub);
                return res.toString();
            }
            while(num-->0)res.append(sub);
            i++;
        }
        ind[0]=i;
        return res.toString();
    }
    public String decodeString(String s) {
        return decode(s,new int []{0});
    }
}