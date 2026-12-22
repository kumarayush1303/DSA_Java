class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        int left = 0;
        int sum = 0;
        double maxavg = Double.NEGATIVE_INFINITY;
        for(int right = 0;right<n;right++){
            sum +=nums[right];
            if(right-left+1 ==k){
                maxavg = Math.max(maxavg,(double)sum/k);
                sum-=nums[left];
                left++;
            }
        }
        return maxavg;
    }
}