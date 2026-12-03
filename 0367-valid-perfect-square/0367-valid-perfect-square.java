class Solution {
    public boolean isPerfectSquare(int num) {
        int low=0;
        int high =num;
        while(low<=high){
             long mid = low+(high-low)/2;
            if(mid*mid==num){
                return true;
            }else if(num>mid*mid){
                low=(int)mid+1;
            }else{
                high = (int)mid-1;
            }
        }
        return false;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna