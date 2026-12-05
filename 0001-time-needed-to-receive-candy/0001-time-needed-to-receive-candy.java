class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        long a= numAdults;
        long c =(long) numChildren +1;

        long bags = Math.min((c+7)/8,(a+c+11)/12);
        return(int) ((bags-1) * 5);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna