class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        sort(nums);
    for(int i =0;i<n;i++){
        if(nums[i]!=i+1){
            return i+1;
        }
    }
return n+1;
    }

    static void sort(int[] arr){
        int i =0;
        int n = arr.length;
        while(i<n){
            int correct = arr[i]-1;
            if(arr[i] > 0 && arr[i] <= n && arr[i] != arr[correct]){
                swap(arr,i,correct);
            }else{
                i++;
            }
        }
    }

    static void swap(int[] arr,int a,int b){
        int temp = arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna