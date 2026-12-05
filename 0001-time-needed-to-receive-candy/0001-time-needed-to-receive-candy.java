class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int children = numChildren + 1;
        int adults = numAdults;

        int time = 0;
        while(children > 0){
            int extraForChildren = Math.max(0, 4-adults);

            int childShare = 8 + extraForChildren;

            if(children <= childShare){
                return time;
            }


            int extraForAdults = Math.max(0, 8-children);

            int adultShare = 4 + extraForAdults;

            children -= childShare;
            adults = Math.max(0, adults - adultShare);

            time += 5;
        }
        return time;        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna