class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer>st=new Stack<>();
        int n = asteroids.length;
        for(int i=0;i<n;i++){
            if(!st.isEmpty() && asteroids[i]<0 && st.peek()>0){
                while(!st.isEmpty() && st.peek()>0 && st.peek()<Math.abs(asteroids[i]))st.pop();
                if(!st.isEmpty() && st.peek()>0 && st.peek()>Math.abs(asteroids[i]))continue;
                if(!st.isEmpty() && st.peek()>0 && st.peek()==Math.abs(asteroids[i])){st.pop();continue;}
            }
            st.push(asteroids[i]);
        }
        int []res=new int[st.size()];
        int i=0;
        for(int num: st)res[i++]=num;
        return res;
    }
}