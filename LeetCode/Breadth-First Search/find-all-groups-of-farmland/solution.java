class Solution {
    public int[][] findFarmland(int[][] land) {
        int n=land.length;
        int m=land[0].length;
        boolean[][] vis=new boolean[n][m];

        List<int[]> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(land[i][j]==1 && !vis[i][j]){
                    int[] end=check(land,i,j,vis);
                    list.add(new int[]{i,j,end[0],end[1]});
                }
            }
        }
        int res[][]=new int[list.size()][4];
        for(int i=0;i<list.size();i++){
            res[i][0]=list.get(i)[0];
            res[i][1]=list.get(i)[1];
            res[i][2]=list.get(i)[2];
            res[i][3]=list.get(i)[3];
        }

        return res;
    }
    int[] check(int[][] land,int i, int j,boolean[][] vis){
        int n=land.length;
        int m=land[0].length;
        int[][] dir={{1,0},{0,1}};
        Queue<int[]> q=new ArrayDeque<>();
        q.offer(new int[]{i,j});
        int row=i;
        int col=j;

        while(!q.isEmpty()){
            int[] curr=q.poll();
            vis[curr[0]][curr[1]]=true;
            for(int[] d:dir){
                int r=d[0]+curr[0];
                int c=d[1]+curr[1];

                if(r>=0 && r<n && c>=0 && c<m && !vis[r][c] && land[r][c]==1){
                    row=Math.max(row,r);
                    col=Math.max(col,c);

                    q.offer(new int[]{r,c});
                    vis[r][c]=true;
                }
            }
        }
        
        return new int[]{row,col};
    }
}