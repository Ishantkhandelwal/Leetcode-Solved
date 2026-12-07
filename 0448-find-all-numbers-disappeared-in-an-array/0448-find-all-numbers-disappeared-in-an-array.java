class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n = nums.length;
        sort(nums);
         List<Integer> ans = new ArrayList<>();
        for(int index=0;index<n;index++){
            if(nums[index] != index +1){
                ans.add(index + 1);
            }
        }
        return ans;

        
    }

    static void sort(int[] nums){
        int i =0;
        int n = nums.length;
        while(i<n){
            int correct = nums[i] -1;
            if(nums[i] != nums[correct]){
                swap(nums,i,correct);
            }else{
                i++;
            }
        }

    }

    static void swap(int[] arr,int a ,int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b]=temp;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna