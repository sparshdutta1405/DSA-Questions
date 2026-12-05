class Solution {
    public String decryptMessage(String s) {
        
        String[] words = s.split(" ");
        StringBuilder ans = new StringBuilder();

        
        for(int i = 0; i < words.length; i++){
            String word = words[i];

            int hash = word.indexOf('#');

            String letters = word.substring(0, hash);
            int key = Integer.parseInt(word.substring(hash + 1));

            int shift = key % 26;

            
            for(int j = 0; j < letters.length(); j++){
                char ch = letters.charAt(j);

                char decrypted = (char) ('a' + (ch - 'a' - shift + 26) % 26);

                ans.append(decrypted);
            }

            if(i < words.length - 1){
                ans.append(" ");
            }
        }

        return ans.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna