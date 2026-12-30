class Solution {
    List<String>res=new ArrayList<>();
    public void store(String s,String[]curr,int idx){
        if(idx==4 && s.length()==0){
            res.add(String.join(".", curr));
            return;
        }
        if(idx==4)return;
        for(int i=1;i<4;i++){
            if(i>s.length())return;
            int num=Integer.parseInt(s.substring(0,i));
            if(num<=255 && num>=0){
                curr[idx]=Integer.toString(num);
                store(s.substring(i,s.length()),curr,idx+1);
            }
            if(s.charAt(0)=='0')return;
        }
    }
    public List<String> restoreIpAddresses(String s) {
        String[]curr=new String[4];
        store(s,curr,0);
        return res;
    }
}