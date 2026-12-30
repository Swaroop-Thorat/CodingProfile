class Solution {
    public int minSubsets(int[] arr) {
        // code here
        Map<Integer,Integer> map=new HashMap<>();
        int max=0;
        for(int i:arr){
            map.put(i,map.getOrDefault(i,0)+1);
            max=Math.max(max,map.get(i));
        }
        return max;
    }
}