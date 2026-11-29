class Solution {
    public boolean[] friendRequests(int n, int[][] res, int[][] req) {
        boolean[] ans=new boolean[req.length];
        DSU uf=new DSU(n);
        for(int i=0;i<req.length;i++){
            int p1=uf.find(req[i][0]);
            int p2=uf.find(req[i][1]);
            if(p1==p2){
                ans[i]=true;
                continue;
            }

            boolean ok=true;
            for(int j=0;j<res.length;j++){
                int u=uf.find(res[j][0]);
                int v=uf.find(res[j][1]);

                if((p1==u && p2==v) || (p1==v && p2==u)){
                    ok=false;
                    break;
                }
            }

            if(ok){
                ans[i]=true;
                uf.union(p1,p2);
            }
        }

        return ans;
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
            if(node==parent[node]){
                return node;
            }
            int par=find(parent[node]);
            parent[node]=par;
            return parent[node];
        }

        void union(int u,int v){
            int parU=find(u);
            int parV=find(v);

            if(parU==parV) return;

            if(size[parU]<size[parV]){
                parent[parU]=parV;
                size[parV]+=size[parU];
            }
            else{
                parent[parV]=parU;
                size[parU]+=size[parV];
            }
        }
    }
}