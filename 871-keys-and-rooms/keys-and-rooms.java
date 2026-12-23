class Solution {
    Set<Integer>set=new HashSet<>();
    public void find(List<List<Integer>>rooms,int room,int []visited){
        visited[room]=1;
        for(int key:rooms.get(room)){
            set.add(key);
            if(visited[key]==0){find(rooms,key,visited);}
        }
        return;
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        set.add(0);
        int []visited=new int [rooms.size()];
        find(rooms,0,visited);
        return set.size()==rooms.size();
    }
}