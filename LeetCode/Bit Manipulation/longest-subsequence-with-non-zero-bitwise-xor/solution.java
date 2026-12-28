class Solution {
    public int longestSubsequence(int[] nums) {
        int xor=0;
        int zero=0;
        for(int i:nums){
            if(i==0) zero++;
            xor^=i;
        }

        if(xor>0) return nums.length;

        return (zero==nums.length)?0:nums.length-1;
    }
}