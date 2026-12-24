class Solution {
    int[] parent;
    int find(int connection) {
        if(parent[connection] != connection) {
            parent[connection] = find(parent[connection]);
        }
        return parent[connection];
    }
    public int makeConnected(int n, int[][] connections) {
        int lines = connections.length;
        if(n-1 > lines) {
            return -1;
        }
        int count = n;
        parent = new int[n];
        for(int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for(int[] connection : connections) {
            int ra = find(connection[0]);
            int rb = find(connection[1]);
            if(ra == rb) {
                continue;
            }
            parent[ra] = rb;
            count--;
        }
        return count-1;
    }
}