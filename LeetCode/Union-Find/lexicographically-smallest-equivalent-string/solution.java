class Solution {
    public String smallestEquivalentString(String s1, String s2, String baseStr) {
        DSU uf=new DSU();
        for(int i=0;i<s1.length();i++){
            int c1=s1.charAt(i) - 'a';
            int c2=s2.charAt(i) - 'a';
            uf.union(c1,c2);
        }

        StringBuilder sb=new StringBuilder();
        for(int i=0;i<baseStr.length();i++){
            char c=(char)(uf.find(baseStr.charAt(i) - 'a') + 'a');
            sb.append(c);
        }

        return sb.toString();
    }

    class DSU{
        int[] parent=new int[26];
        DSU(){
            for(int i=0;i<26;i++){
                parent[i]=i;
            }
        }

        int find(int node){
            if(node==parent[node]) return node;
            return parent[node]=find(parent[node]);
        }

        void union(int u,int v){
            int p1=find(u);
            int p2=find(v);

            if(p1==p2) return;

            if(p1<p2){
                parent[p2]=p1;
            }
            else{
                parent[p1]=p2;
            }
        }
    }
}