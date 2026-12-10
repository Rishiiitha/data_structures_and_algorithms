import java.util.*;

class Solution {
    public int orderOfLargestPlusSign(int n, int[][] mines) {
        int[][] grid = new int[n][n];
        int[][] left = new int[n][n];
        int[][] right = new int[n][n];
        int[][] up = new int[n][n];
        int[][] down = new int[n][n];

        for(int[] row : grid) Arrays.fill(row, 1);

        for(int[] mine : mines)
            grid[mine[0]][mine[1]] = 0;

        for(int i = 0; i < n; i++) {
            int last = -1;

            for(int j = 0; j < n; j++) {
                if(grid[i][j] == 0) last = j;
                left[i][j] = last;
            }

            last = n;

            for(int j = n - 1; j >= 0; j--) {
                if(grid[i][j] == 0) last = j;
                right[i][j] = last;
            }
        }

        for(int j = 0; j < n; j++) {
            int last = -1;

            for(int i = 0; i < n; i++) {
                if(grid[i][j] == 0) last = i;
                up[i][j] = last;
            }

            last = n;

            for(int i = n - 1; i >= 0; i--) {
                if(grid[i][j] == 0) last = i;
                down[i][j] = last;
            }
        }

        int ans = 0;

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] == 0) continue;

                int a = j - left[i][j];
                int b = right[i][j] - j;
                int c = i - up[i][j];
                int d = down[i][j] - i;

                int order = Math.min(Math.min(a, b), Math.min(c, d));

                ans = Math.max(ans, order);
            }
        }

        return ans;
    }
}