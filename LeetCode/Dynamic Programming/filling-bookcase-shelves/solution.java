class Solution {
    // Integer[] memo;
    // public int minHeightShelves(int[][] books, int shelfWidth) {
    //     memo=new Integer[books.length];
    //     return rec(books,shelfWidth,0);
    // }
    // int rec(int[][] books,int sw,int idx){
    //     if(idx>=books.length) return 0;

    //     if(memo[idx]!=null) return memo[idx];

    //     int minH=Integer.MAX_VALUE;
    //     int maxH=Integer.MIN_VALUE;
    //     int currW=0;
    //     for(int i=idx;i<books.length;i++){
    //         maxH=Math.max(maxH,books[i][1]);
    //         currW+=books[i][0];
    //         if(currW>sw) break;
    //         minH=Math.min(minH,rec(books,sw,i+1)+maxH);
    //     }
    //     return memo[idx]=minH;
    // }
    public int minHeightShelves(int[][] books, int shelfWidth){
        int n=books.length;
        int[] dp=new int[n+1];
        
        for(int i=n-1;i>=0;i--){
            int currW=0,currH=0,ans=Integer.MAX_VALUE;
            for(int j=i;j<n;j++){
                currW+=books[j][0];
                currH=Math.max(currH,books[j][1]);
                if(currW>shelfWidth) break;
                ans=Math.min(ans,dp[j+1]+currH);
            }
            dp[i]=ans;
        }
        return dp[0];
    }
}