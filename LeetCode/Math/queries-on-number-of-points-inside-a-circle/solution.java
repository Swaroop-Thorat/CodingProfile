class Solution {
    public int[] countPoints(int[][] points, int[][] queries) {
        int[] res=new int[queries.length];
        int idx=0;
        for(int[] q:queries){
            int x=q[0],y=q[1],r=q[2];
            for(int[] p:points){
                int dx=p[0]-x;
                int dy=p[1]-y;

                if(dx*dx + dy*dy <= r*r) res[idx]++;
            }
            idx++;
        }
        return res;
    }
}