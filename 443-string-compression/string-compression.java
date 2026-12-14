class Solution {
    public int compress(char[] chars) {
      int n=chars.length;
      int z=0;
      for(int i=0;i<n;i++){
        int k=i+1;
        while(k<n && chars[i]==chars[k]){k++;}
        chars[z++]=chars[i];
        if(k-i>1){
            String cnt=Integer.toString(k-i);
            for(int t=0;t<cnt.length();t++)chars[z++]=cnt.charAt(t);
        }
        i=k-1;
      }
      return z;
    }
}