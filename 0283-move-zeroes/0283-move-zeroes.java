class Solution {
    public void moveZeroes(int[] nums) {
        int j =0;
        int n = nums.length;
        for(int i =0;i<n;i++){
            if(nums[i]!=0){
                swap(nums,i,j);
                j++;
            }
            
        }
        
    }
    static void swap(int[] nums,int i,int j){
        int temp = nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna