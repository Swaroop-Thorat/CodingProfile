class Solution {
    public int[] countBits(int n) {
        int[] ans=new int[n+1];
        for(int i=1;i<=n;i++){
            ans[i]=bit(i);
        }
        return ans;
    }
    int bit(int i){
        int count=0;
        while(i>0){
            if(i%2!=0) count++;
            i>>=1;
        }
        return count;
    }
}