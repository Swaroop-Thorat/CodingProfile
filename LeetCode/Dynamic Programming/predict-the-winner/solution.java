class Solution {
    Integer[][] memo;
    public boolean predictTheWinner(int[] nums) {
        memo=new Integer[nums.length][nums.length];
        return rec(nums,0,nums.length-1)>=0;
    }
    int rec(int[] nums,int i,int j){
        if(i==j){
            return memo[i][j]=nums[i];
        }
        if(memo[i][j]!=null) return memo[i][j];

        return memo[i][j]=Math.max(nums[i]-rec(nums,i+1,j),nums[j]-rec(nums,i,j-1));
    }
}