class Solution {
    public int searchInsert(int[] nums, int target) {
        int low=0;
        int n = nums.length;
        int high =n-1;
        while(low<=high){
            int mid = low +(high-low)/2;
            if(target==nums[mid]){
                return mid;
            }else if(target>nums[mid]){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return low;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna