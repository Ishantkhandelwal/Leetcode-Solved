class Solution {
    public int[] buildArray(int[] nums) {
        int[] ans = new int[nums.length];;
        int n = nums.length;
        for(int i =0;i<n;i++){
            ans[i]=nums[nums[i]];
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna