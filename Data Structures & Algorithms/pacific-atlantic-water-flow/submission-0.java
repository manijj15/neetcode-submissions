class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        if (heights == null || heights.length == 0) {
            return new ArrayList<>();
        }

        int rows = heights.length;
        int columns = heights[0].length;
        HashSet<String> pacific = new HashSet<>();
        HashSet<String> atlantic = new HashSet<>();

        for (int r = 0; r < rows; r++) {
            dfs(heights, rows, columns, r, 0, pacific);
            dfs(heights, rows, columns, r, columns-1, atlantic);
        }

        for (int c = 0; c < columns; c++) {
            dfs(heights, rows, columns, 0, c, pacific);
            dfs(heights, rows, columns, rows-1, c, atlantic);
        }

        List<List<Integer>> result = new ArrayList<>();
        for (String cell: pacific) {
            if (atlantic.contains(cell)) {
                String[] parts = cell.split(",");
                result.add( Arrays.asList(Integer.parseInt(parts[0]), Integer.parseInt(parts[1])) );
            }
        }
        return result;
    }

    private void dfs(int[][] heights, int rows, int columns, int r, int c, Set<String> ocean) {
        ocean.add(r + "," + c);
        int[][] directions = {
            {1, 0},
            {-1, 0},
            {0, 1},
            {0, -1}         
        };

        for (int[] direction: directions) {
            int nr = r + direction[0];
            int nc = c + direction[1];

            if (nr >= 0 && nr < rows && nc >= 0 && nc < columns) {
                String key = nr + "," + nc;
                if(!ocean.contains(key) && heights[nr][nc] >= heights[r][c]) {
                    dfs(heights, rows, columns, nr, nc, ocean);
                }
            }
        }
    }
}
