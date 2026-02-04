package array;

import java.util.ArrayDeque;
import java.util.Queue;

public class Matrix01 {
    int[] DIR = new int[]{0, 1, 0, -1, 0};

    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length; // The distance of cells is up to (M+N), m rows, n columns

        Queue<int[]> q = new ArrayDeque<>();

        // first we mark with -1 the tiles tha wasn't processed
        for (int r = 0; r < m; ++r)
            for (int c = 0; c < n; ++c)
                if (mat[r][c] == 0) q.offer(new int[]{r, c}); // add coordinate pair where the ocurrence is 0 so the distance is zero
                else mat[r][c] = -1; // Marked as not processed yet!
        

    
        // [[0,0,0],
        // [0,-1,0],
        // [0,0,0]]

        // second stage
        // [0,  1,  -1]
        // [1, -1,  1]
        // [-1, 1,  0]

        while (!q.isEmpty()) {
            // get the row and column where there is a zero
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
            // percurr the array in four directions
            for (int i = 0; i < 4; ++i) {
                int nr = r + DIR[i]; // 0 + 0 -> 0
                int nc = c + DIR[i+1]; // 0 + 
                if (nr < 0 || nr == m || nc < 0 || nc == n || mat[nr][nc] != -1) continue;
                mat[nr][nc] = mat[r][c] + 1;
                q.offer(new int[]{nr, nc});
            }
        }

        return mat;
    }
}
