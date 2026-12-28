class Solution {
    public int[] xorQueries(int[] arr, int[][] queries) {
         int n=arr.length;
         int[] pre=new int[n+1];

         for(int i=1;i<=n;i++){
            pre[i]=arr[i-1]^pre[i-1];
         }

         int res[]=new int[queries.length];
         for(int i=0;i<queries.length;i++){
            int l=queries[i][0];
            int r=queries[i][1];
            res[i]=pre[r+1]^pre[l];
         }
        return res;
    }
}