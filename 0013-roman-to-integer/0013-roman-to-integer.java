class Solution {
    public int romanToInt(String s) {
        HashMap <Character, Integer> roman  = new HashMap<>();

        roman.put('I', 1);
        roman.put('V', 5);
        roman.put('X', 10);
        roman.put('L', 50);
        roman.put('C', 100);
        roman.put('D', 500);
        roman.put('M', 1000);

        int total = 0;
        int n = s.length();

        for(int i =0; i < n ; i++){
            int currentValue = roman.get(s.charAt(i));

            if(i + 1 < n && currentValue < roman.get(s.charAt(i+1))){
                total -= currentValue;
            }else{
                total += currentValue;
            }
        }
        return total;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna