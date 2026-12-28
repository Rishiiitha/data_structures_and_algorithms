class Solution {
    public int minFlips(int a, int b, int c) {
        int res=0;
       while(c>0){
        //System.out.println(a+" "+b+" "+c);
        int x=a&1;
        int y=b&1;
        int z=c&1;
        if(z==1){if(x==0 && y==0)res++;}
        else{
            if(x==1)res++;
            if(y==1)res++;
        }
        c>>=1;a>>=1;b>>=1;
       } 
       while(a>0){res+=a&1;a>>=1;}
       while(b>0){res+=b&1;b>>=1;}
       return res;
    }
}