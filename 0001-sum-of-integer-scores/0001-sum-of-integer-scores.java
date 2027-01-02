class Solution {
    public int scoresSum(int[] nums) {
        int totalSum = 0;
        for(int num: nums){
            int[] freq = new int[10];
            int n = Math.abs(num);

            while(n > 0){
                freq[n % 10]++;
                n /= 10;
            }

            for(int d = 0; d < 10; d++){
                if(freq[d] >= 2){
                    totalSum += d * freq[d];
                }
            }
        }

        return totalSum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna