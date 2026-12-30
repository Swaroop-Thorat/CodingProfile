class Solution {
    public long wonderfulSubstrings(String word) {
        Map<Integer,Long> map=new HashMap<>();
        map.put(0,1L);
        int xor=0;
        long res=0;
        for(int i=0;i<word.length();i++){
            xor^=(1 << (word.charAt(i) - 'a'));
            res+=map.getOrDefault(xor,0L);
            for(int j=0;j<10;j++){
                int tar=(1 << j);
                res+=map.getOrDefault((xor^tar),0L);  
            }
            map.put(xor,map.getOrDefault(xor,0L)+1);
        }

        return res;
    }
}