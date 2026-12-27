class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        if(x < 70){
            int maxFastLevels = 70 -x;
            int canGain = Math.min(maxFastLevels, t/fastRate);
            x += canGain;
            t -= canGain * fastRate;
        }

        if(x >= 70 && x < 100){
            int maxSlowLevels = 100 - x;
            int canGain = Math.min(maxSlowLevels, t/slowRate);
            x += canGain;
        }
        return x;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna