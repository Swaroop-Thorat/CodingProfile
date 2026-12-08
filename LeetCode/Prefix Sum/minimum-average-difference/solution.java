class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[] pre=new long[n];
        long[] post=new long[n+1];
        long min=Long.MAX_VALUE;
        int res=-1;
        long sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            pre[i]=sum/(i+1);
        }
        sum=0;
        for(int i=n-1;i>=0;i--){
            sum+=nums[i];
            post[i]=sum/(n-i);
        }

        for(int i=n-1;i>=0;i--){
            long diff=Math.abs(post[i+1]-pre[i]);
            if(diff<=min){
                min=diff;
                res=i;
            }
        }
        return res;
    }
}