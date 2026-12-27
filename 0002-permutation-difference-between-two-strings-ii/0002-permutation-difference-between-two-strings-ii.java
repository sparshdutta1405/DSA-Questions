class Solution {
    public long findPermutationDifference(String s, String t) {
        List<Integer>[] posS = new ArrayList[26];
        List<Integer>[] posT = new ArrayList[26];

        for(int i = 0; i < 26; i++){
            posS[i] = new ArrayList<>();
            posT[i] = new ArrayList<>();
            
        }

        int n = s.length();
        for(int i = 0; i< n; i++){
            posS[s.charAt(i) - 'a'].add(i);
            posT[t.charAt(i) - 'a'].add(i);
        }

        long totalDiff = 0;
        for(int c = 0; c < 26; c++){
            List<Integer> listS = posS[c];
            List<Integer> listT = posT[c];
            for(int k = 0; k < listS.size(); k++){
                totalDiff += Math.abs(listS.get(k) - listT.get(k));
            }
        }

        return totalDiff;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna