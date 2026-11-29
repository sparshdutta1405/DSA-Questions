class Solution {
    public int findMirrorException(int[] nums) {
        for(int x : nums){
            int p = 0;
            int t = x;
            while(t>0){
                p = p*10 + t%10;
                t/=10;
                
            }
            boolean f = false;
            for(int y : nums){
                if(y==p){
                    f= true;
                    break;
                    
                }}
                if(!f) return x;
            
            
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna