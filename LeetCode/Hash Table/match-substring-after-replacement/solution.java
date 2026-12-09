class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character,Set<Character>> map=new HashMap<>();
        for(char[] m:mappings){
            map.putIfAbsent(m[0],new HashSet<>());
            Set<Character> st=map.get(m[0]);
            st.add(m[1]);
            map.put(m[0],st);
        }

        for(int i=0;i<s.length()-sub.length()+1;i++){
            int idx=i;
            boolean match=false;
            for(int j=0;j<sub.length();j++){
                char a=s.charAt(idx++);
                char b=sub.charAt(j);
                Set<Character> set=map.getOrDefault(b,new HashSet<>());
                if(a!=b && !set.contains(a)){
                    match=false;
                    break;
                }

                if(a==b || set.contains(a)){
                    match=true;
                }
            }
            if(match) return true;
        }

        return false;
    }
}