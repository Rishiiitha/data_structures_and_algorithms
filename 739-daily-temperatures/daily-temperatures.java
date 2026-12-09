class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int []res=new int[temperatures.length];
        int n=temperatures.length;
        Stack<Integer>st=new Stack<>();
        for(int i=n-1;i>-1;i--){
            while(!st.isEmpty() && temperatures[i]>=temperatures[st.peek()])st.pop();
            if(st.isEmpty())res[i]=0;
            else res[i]=st.peek()-i;
            st.push(i);
        }
        return res;
    }
}