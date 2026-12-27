class Solution {
    public boolean isIsomorphic(String s, String t) {
        
        for(int i=0;i<s.length();i++){
            for(int j=i+1;j<s.length();j++){
                if((s.charAt(i)==s.charAt(j)) != (t.charAt(i)==t.charAt(j))) {
                return false;
            }
        }
    }
    return true;
   }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna