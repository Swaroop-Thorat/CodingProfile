class Solution {
    Integer[][][] memo;
    int MOD=(int)(1e9)+7;
    public int numOfArrays(int n, int m, int k) {
        if(k==0) return 0;
        memo=new Integer[n+1][k+1][m+1];
        return rec(n,m,k,0,0);
    }
    int rec(int n,int m,int k,int idx,int prev){
        if(idx>=n){
            if(k==0) return 1;
            return 0;
        }
        if(memo[idx][k][prev]!=null) return memo[idx][k][prev];
        int count=0;
        
        for(int i=1;i<=m;i++){
            if(k>0 && prev<i){
                count=(count+rec(n,m,k-1,idx+1,i))%MOD;
            }
            else if(k>=0 && prev>=i){
                count=(count+rec(n,m,k,idx+1,prev))%MOD;
            }
        }

        return memo[idx][k][prev]=count;
    }
}