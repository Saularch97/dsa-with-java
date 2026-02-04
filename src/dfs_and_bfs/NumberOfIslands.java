package dfs_and_bfs;

public class NumberOfIslands {
    public int numIslands(char[][] grid) {
        int count = 0;
        for(int i = 0; i < grid.length;i++) {
            for(int j = 0; j < grid[0].length;j++) {
                if (grid[i][j] == '1') {
                    count++;
                    eraseAdjacent(grid, i, j);
                }
            }
        }

        return count;
    }

    void eraseAdjacent(char[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) return;

        if (grid[r][c] == '0') return;

        grid[r][c] = '0';

        eraseAdjacent(grid, r + 1, c);
        eraseAdjacent(grid, r - 1, c);
        eraseAdjacent(grid, r, c + 1);
        eraseAdjacent(grid, r, c - 1);
    }
}
