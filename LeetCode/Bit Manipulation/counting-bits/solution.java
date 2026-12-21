class Solution {
    public int[] countBits(int n) {
        int[] ans=new int[n+1];
        if(n>1) ans[2]=1;
        for(int i=1;i<=n;i++){
            ans[i]=ans[i/2];
            if(i%2!=0) ans[i]++;
        }
        return ans;
    }
    // int bit(int i){
    //     int count=0;
    //     while(i>0){
    //         if(i%2!=0) count++;
    //         i>>=1;
    //     }
    //     return count;
    // }
}