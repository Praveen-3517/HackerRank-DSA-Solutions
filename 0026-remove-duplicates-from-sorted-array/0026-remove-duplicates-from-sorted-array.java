class Solution {
    public int removeDuplicates(int[] nums) {
    int slow = 0;
    for(int fast=1;fast<nums.length;fast++){
        if(nums[slow] != nums[fast]){
            slow++;
            nums[slow]= nums[fast];
        }
    }
    return slow+1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna