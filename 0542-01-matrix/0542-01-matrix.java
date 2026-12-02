class Solution {
    public int[][] updateMatrix(int[][] mat) {
        
        int[][] distance = new int[mat.length][mat[0].length];

        Queue<int[]> queue = new ArrayDeque<>();

        for(int[] win: distance){
            Arrays.fill(win, -1);
        }

        for(int i = 0; i < mat.length; i++){
            for(int j = 0; j < mat[0].length; j++){
                if(mat[i][j] == 0){
                    distance[i][j] = 0;
                    queue.offer(new int[]{i, j});
                }
            }
        }

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        while(!queue.isEmpty()){
            int[] v = queue.poll();
            int si = v[0];
            int sj = v[1];

            for(int i = 0; i < 4; i++){
                int nr = si + dx[i];
                int nc = sj + dy[i];


                if(nr >= 0 && nr < mat.length && nc >= 0 && nc < mat[0].length && distance[nr][nc] == -1){
                    distance[nr][nc] = distance[si][sj] + 1;
                    queue.offer(new int[]{nr, nc});
                }
            }
        }
        return distance;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna