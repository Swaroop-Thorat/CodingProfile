class Solution {
    Integer[] memo;
    public int minTime(int[] times) {
        // code here
        memo=new Integer[times.length+1];
        Arrays.sort(times);
        return solve(times.length-1,times);
    }
    public int solve(int i,int[] arr){
        if(i==0) return arr[0];
        if(i==1) return arr[1];
        if(memo[i]!=null) return memo[i];
        
        int wayOne=solve(i-1,arr)+arr[0]+arr[i];
        int wayTwo=solve(i-2,arr)+arr[0]+(2*arr[1])+arr[i];
        
        return memo[i]=Math.min(wayOne,wayTwo);
    }
}