class Solution {
    public int minDeletion(String s, int k) {
        int[] map=new int[26];
        for(char c:s.toCharArray()){
            map[c - 'a']++;
        }
        Arrays.sort(map);
        int count=0;

        for(int i=25;i>=0;i--){
            if(map[i]==0) return count;
            if(k==0){
                count+=map[i];
            }
            else{
                k--;
            }
        }
        return count;
    }
}