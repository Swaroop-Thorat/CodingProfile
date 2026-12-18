class Solution {
    Long[] memo;
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n=nums.length;
        memo=new Long[n+1];
        long[] preNums=new long[n];
        long[] preCost=new long[n+1];
        preNums[0]=nums[0];
        for(int i=1;i<n;i++){
            preNums[i]=preNums[i-1]+nums[i];
            preCost[i]=preCost[i-1]+cost[i-1];
        }
        preCost[n]=preCost[n-1]+cost[n-1];
        return rec(preNums,preCost,k,0);
    }
    long rec(long[] nums,long[] cost,int k, int idx){
        if(idx>=nums.length) return 0;

        if(memo[idx]!=null) return memo[idx];
        long ans=Long.MAX_VALUE;
        for(int j=idx;j<nums.length;j++){
            long lft=nums[j];
            long rht=cost[j+1]-cost[idx];
            ans=Math.min(ans,lft*rht+rec(nums,cost,k,j+1));
        }
        return memo[idx]= ans+(long) k*(cost[nums.length]-cost[idx]);
    }
}