class Solution {
    public int longestValidSubarray(int[] nums) {
        int n = nums.length;
        int maxLen = 0;
        for(int i = 0; i < n; i++){
            if(n - 1 <= maxLen){
                break;
            }

            long sum = 0;
            Set<Long> seen = new HashSet<>();

            for(int j = i; j < n; j++){
                long val = nums[j];
                sum += val;
                seen.add(val);


                int len = j - i + 1;
                if(len > maxLen && len >= 2 && sum % len == 0){
                    long avg = sum/len;
                    if(!seen.contains(avg)){
                        maxLen = len;
                    }
                }
            }
        }
        return maxLen;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna