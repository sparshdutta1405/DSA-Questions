class Solution {

    private static final int[] DIRS = {-1, 0, 1, 0, -1};


    public int maxDistance(int[][] grid) {
        int n = grid.length;

        Queue<int[]> queue = new ArrayDeque<>();


        for(int i = 0; i< n; i++){
            for( int j = 0; j < n; j++){
                if(grid[i][j] == 1){
                    queue.add(new int[]{i, j});
                }
            }
        }

        if (queue.isEmpty() || queue.size() == n * n) {
            return -1;
        }


        int maxDist = -1;

        while(!queue.isEmpty()){
            int levelSize = queue.size();
            maxDist++;

            for(int s = 0; s < levelSize; s++){
                int[] v = queue.poll();
                int si = v[0];
                int sj = v[1];

                for(int i = 0; i < 4 ; i++){
                    int nr = si + DIRS[i];
                    int nc = sj + DIRS[i + 1];

                    if(nr >= 0 && nr < n && nc >= 0 && nc < n && grid[nr][nc] == 0) {
                        grid[nr][nc] = 1; 
                        queue.offer(new int[]{nr, nc});
                    }
                }
            }
        }
        return maxDist;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna