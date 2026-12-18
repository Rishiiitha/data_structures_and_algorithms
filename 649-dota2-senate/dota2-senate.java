class Solution {
    public String predictPartyVictory(String s) {
        Deque<Character>q=new ArrayDeque<>();
        int dc=0,rc=0;
        int killd=0,killr=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c=='D' && killd>0)killd--;
            else if(c=='D'){q.offer('D');dc++;killr++;}
            else if(c=='R'&& killr>0){killr--;}
            else {q.offer('R');rc++;killd++;}
        }
        while(!q.isEmpty()){
            if(q.size()==dc)return "Dire";
            if(q.size()==rc)return "Radiant";
            char c=q.poll();
            if(c=='D' && killd>0){killd--;dc--;}
            else if(c=='D'){q.offer('D');killr++;}
            else if(c=='R'&& killr>0){killr--;rc--;}
            else {q.offer('R');killd++;}
        }
        return "Dire";
    }
}