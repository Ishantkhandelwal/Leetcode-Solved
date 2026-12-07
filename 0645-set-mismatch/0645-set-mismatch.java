
class Solution {
    public int[] findErrorNums(int[] nums) {
        sort(nums);
        int n = nums.length;
        for(int i =0;i<n;i++){
            if(nums[i] != i+1){
                return new int[]{nums[i],i+1};

            }
        }
        return new int[]{-1,-1};
    }

    static void sort(int[] nums) {
        int n = nums.length;
        int i = 0;
        while (i < n) {
            int correct = nums[i] - 1;
            if (nums[i] != nums[correct]) {
                swap(nums, i, correct);
            } else {
                i++;
            }
        }
    }
    static void swap(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}




// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna