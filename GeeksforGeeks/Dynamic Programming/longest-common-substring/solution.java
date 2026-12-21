class Solution {
    public int longCommSubstr(String s1, String s2) {
        // code here
        int n=s1.length(),m=s2.length();
        int[][] dp=new int[n+1][m+1];
        int ans=0;
        
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(s1.charAt(i)==s2.charAt(j)){
                    dp[i+1][j+1]=dp[i][j]+1;
                    ans=Math.max(ans,dp[i+1][j+1]);
                }
                else{
                    dp[i+1][j+1]=0;
                }
            }
        }
        return ans;
    }
    
}