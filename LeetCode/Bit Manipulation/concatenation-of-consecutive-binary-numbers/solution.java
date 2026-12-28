class Solution {
    public int concatenatedBinary(int n) {
        int MOD=(int) (1e9)+7;
        int currBits=0;
        long res=0;
        for(int i=1;i<=n;i++){
            if((i & (i-1))==0) currBits++;
            res=((res<<currBits) | i)%MOD;
        }
        return (int) res;
    }
}