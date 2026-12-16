class Solution {
    public int orangesRotting(int[][] grid) {
        if ( grid == null || grid.length == 0) {
            return -1;
        }

        int rows = grid.length;
        int columns = grid[0].length;
        Queue<int[]> q = new ArrayDeque<>();
        int[][] directions = {{-1, 0}, {0, -1}, {0, 1}, {1, 0}};

        int fresh = 0;
        int rotten = 0;
        int time = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                if (grid[r][c] == 1) {
                    fresh++;
                }

                if (grid[r][c] == 2) {
                    rotten++;
                    q.offer(new int[] {r,c});
                }
            }
        }

        while(!q.isEmpty() && fresh > 0) {
            time++;

            int len = q.size();
            for(int s = 0; s < len; s++) {
                int[] curr = q.poll();
                int r = curr[0];
                int c = curr[1];

                for (int[] dir : directions) {
                    int nr = r + dir[0];
                    int nc = c + dir[1];

                    if (nc < columns && nc >= 0 && nr < rows && nr >=0) {
                        if (grid[nr][nc] == 1) {
                            grid[nr][nc] = 2;
                            q.offer(new int[]{nr, nc});
                            fresh--;
                        }
                    }
                }
            }
        }

        return fresh == 0 ? time : -1;
    }
}
