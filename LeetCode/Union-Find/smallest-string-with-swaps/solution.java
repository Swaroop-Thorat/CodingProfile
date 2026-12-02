class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        DSU uf=new DSU(n);

        for(List<Integer> p:pairs){
            uf.union(p.get(0),p.get(1));
        }
        Map<Integer,List<Integer>> idx=new HashMap<>();
        for(int i=0;i<n;i++){
            idx.putIfAbsent(uf.find(i),new ArrayList<>());
            List<Integer> temp=idx.get(uf.find(i));
            temp.add(i);
            idx.put(uf.find(i),temp);
        }

        Map<Integer,String> chars=new HashMap<>();
        for(int key:idx.keySet()){
            StringBuilder sb=new StringBuilder();
            for(int i:idx.get(key)){
                sb.append(s.charAt(i));
            }
            char[] arr=sb.toString().toCharArray();
            Arrays.sort(arr); 
            chars.put(key,new String(arr));
        }

        Map<Integer,Integer> curr=new HashMap<>();
        StringBuilder res=new StringBuilder();
        for(int i=0;i<n;i++){
            int par=uf.find(i);
            curr.putIfAbsent(par,0);
            String str=chars.get(par);
            int index=curr.get(par);
            res.append(str.charAt(index));
            curr.put(par,index+1);
        }

        return res.toString();
    }
    class DSU{
        int[] parent;
        int[] size;

        DSU(int n){
            parent=new int[n];
            size=new int[n];

            for(int i=0;i<n;i++){
                parent[i]=i;
                size[i]=1;
            }
        }

        int find(int node){
            if(parent[node]==node) return node;
            return parent[node]=find(parent[node]);
        }

        void union(int u,int v){
            int p1=find(u);
            int p2=find(v);

            if(p1==p2) return;

            if(size[p1]<size[p2]){
                parent[p1]=p2;
                size[p2]+=size[p1];
            }
            else{
                parent[p2]=p1;
                size[p1]+=size[p2];
            }
        }
    }
}