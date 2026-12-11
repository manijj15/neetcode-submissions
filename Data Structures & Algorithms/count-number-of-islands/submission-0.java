class Solution {
    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        int rows = grid.length;
        int columns = grid[0].length;
        int total = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                if (grid[r][c] == '1') {
                    total++;
                    dfs(grid, r, c, rows, columns);
                }
            }
        }

        return total;
    }

    private void dfs(char[][] grid, int r, int c, int rows, int columns) {
        grid[r][c] = '0';

        if (r + 1 < rows && grid[r+1][c] == '1') {
            dfs(grid, r + 1, c, rows, columns);
        }
        if (r - 1 >= 0 && grid[r-1][c] == '1') {
            dfs(grid, r - 1, c, rows, columns);
        }
        if (c + 1 < columns && grid[r][c+1] == '1') {
            dfs(grid, r, c + 1, rows, columns);
        }
        if (c - 1 >= 0 && grid[r][c-1] == '1') {
            dfs(grid, r, c - 1, rows, columns);
        }

        return;
    }
}
