class Solution {
    public String removeStars(String s) {
       Stack<Character>st=new Stack<>();
       for(int i=0;i<s.length();i++){
        char c=s.charAt(i);
        if(c=='*')st.pop();
        else st.push(c);
       }
       String res = st.stream()
               .map(String::valueOf)
               .collect(Collectors.joining());
       return res; 
    }
}