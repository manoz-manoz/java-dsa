class Solution {
    public int[] runningSum(int[] nums) {
        int n=nums.length;
        if(n==0)
        return new int[]{};
        int run_sum[]=new int[n];
        run_sum[0]=nums[0];
        for(int i=1;i<n;i++)
        {
            run_sum[i]=nums[i]+run_sum[i-1];

        }
        return run_sum;
        
    }
}