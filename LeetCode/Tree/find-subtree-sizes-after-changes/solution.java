class Solution {
    public int[] findSubtreeSizes(int[] parent, String s) {
        int n=parent.length;
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=1;i<n;i++){
            adj.get(parent[i]).add(i);
        }

        int[] newParent=parent.clone();
        Map<Character,Integer> map=new HashMap<>();
        dfs(newParent,adj,0,map,s);

        List<List<Integer>> adj2=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj2.add(new ArrayList<>());
        }
        for(int i=1;i<n;i++){
            adj2.get(newParent[i]).add(i);
        }

        int[] res=new int[n];
        res[0]=Size(res,adj2,0);
        return res;
    }

    void dfs(int[] p,List<List<Integer>> adj,int node,Map<Character,Integer> map,String s){

        char c=s.charAt(node);
        if(map.containsKey(c)){
            p[node]=map.get(c);
        }
        if(adj.get(node).size()==0) return;
        int size=0;
        int prev=map.getOrDefault(c,-1);
        map.put(c,node);
        for(int n:adj.get(node)){
            dfs(p,adj,n,map,s);
        } 
        if(prev==-1){
            map.remove(c);
        }
        else{
            map.put(c,prev);
        }
        return;
    }

    int Size(int[] res,List<List<Integer>> adj,int node){
        if(adj.get(node).size()==0) return res[node]=1;
        int size=0;
        for(int n:adj.get(node)){
            size+=Size(res,adj,n);
        } 
        return res[node]=size+1;
    }
}