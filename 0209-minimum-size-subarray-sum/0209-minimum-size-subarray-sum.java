class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int start=0;
        int sum=0;
        int minlength=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            while(sum>=target){
                minlength=Math.min(minlength,i-start+1);
                sum-=nums[start];
                start++;
            }
            
        }
        if(minlength==Integer.MAX_VALUE){
            return 0;
        }
    
           return minlength;
        
    }
}