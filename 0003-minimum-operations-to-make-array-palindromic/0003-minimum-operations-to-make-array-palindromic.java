class Solution {
        HashMap <Integer, Integer> parent = new HashMap<>();

        int find(int x){
            if(parent.get(x) != x){
                parent.put(x, find(parent.get(x)));
            }
            return parent.get(x);
        }
        void union (int x, int y){
            int px = find(x);
            int py = find(y);

            if(px != py){
                parent.put(px, py);
            }
        }

    public int minOperations(int[] nums){
        for(int x: nums)   {
             parent.put(x, x);
        }

        int n = nums.length;

        int i = 0, j = n-1;

        while(i < j){
            union (nums[i], nums[j]);
            i++;
            j--;
        }

        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> components = new HashSet<>();

        for(int x: nums){
            set.add(x);
            components.add(find(x));
        }

        return set.size()- components.size();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna