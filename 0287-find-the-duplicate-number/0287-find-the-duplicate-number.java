// class Solution {
//     public int findDuplicate(int[] nums) {
//         sort(nums);
//         int n = nums.length;
//         for(int i=0;i<n-1;i++){
//             if(nums[i]==nums[i+1]){
//                 return nums[i];
//             }
//         }

//         return -1;

//     }
//     static void sort(int[] arr){
//         int i =0;
//         int n = arr.length;
//         while(i<n){
//             // int correct = arr[i] -1;
//             if(arr[i]!=arr[correct]){
//                 swap(arr,i,correct);
//             }else{
//                 i++;
//             }
//         }
//     }

//    static void swap(int[] arr, int first, int second) {
//         int temp = arr[first];
//         arr[first] = arr[second];
//         arr[second] = temp;
//     }
// }

class Solution {
    public int findDuplicate(int[] nums) {
        int i = 0;
        int n = nums.length;

        while (i < n) {
            int correct = nums[i] - 1;

            if (nums[i] != nums[correct]) {
                swap(nums, i, correct);
            } else if (i != correct) {
                return nums[i];
            } else {
                i++;
            }
        }

        return -1;
    }

    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna