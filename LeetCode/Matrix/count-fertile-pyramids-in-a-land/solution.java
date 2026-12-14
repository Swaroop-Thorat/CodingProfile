class Solution {
    int count=0;
    public int countPyramids(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
 
        for(int i=0;i<n;i++){
           for(int j=0;j<m;j++){
                if(grid[i][j]!=1) continue;
                int min=Math.min(j,m-1-j);
                Apex(grid,i,j,Math.min(n-1-i,min));
                InApex(grid,i,j,Math.min(min,i));
           }
        }
        return count;
    }
    void Apex(int[][] grid,int i,int j, int lim){
        for(int a=1;a<=lim;a++){
            for(int b=j-a;b<=j+a;b++){
                if(grid[i+a][b]==0){
                    return;
                }
            }
            count++;
        }
    }
    void InApex(int[][] grid,int i,int j, int lim){
        for(int a=1;a<=lim;a++){
            for(int b=j-a;b<=j+a;b++){
                if(grid[i-a][b]==0){
                    return;
                }
            }
            count++;
        }
    }
}