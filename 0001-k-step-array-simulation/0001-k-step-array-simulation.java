class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;

        for(int j = 0; j < k; j++){
            int[] updated = Arrays.copyOf(nums, n);

            for(int i = 0; i < n; i++){
                if(i > 0 && nums[i] > nums[i-1]){
                    updated[i]++;
                }

                if(i < n -1 && nums[i] <= nums[i+1]){
                    updated[i]--;
                }
            }

            nums = updated;
        }

        return nums;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna