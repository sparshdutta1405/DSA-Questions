class Solution {
    public int shortestPath(ArrayList<ArrayList<Integer>> adj, int source, int dest) {
        // code here
        
        if(source == dest){
            return 0;
        }
        
        
        int n = adj.size();
        int[] dist = new int[n];
        Arrays.fill(dist, -1);
        
        Queue<Integer> queue = new ArrayDeque<>();
        dist[source] = 0;
        queue.offer(source);
        
        
        while (!queue.isEmpty()) {
            int node = queue.poll();

            for (int v : adj.get(node)) {
                if (dist[v] == -1) {
                    dist[v] = dist[node] + 1;
                    if (v == dest) {
                        return dist[v];
                    }
                    queue.offer(v);
                }
            }
        }

        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna