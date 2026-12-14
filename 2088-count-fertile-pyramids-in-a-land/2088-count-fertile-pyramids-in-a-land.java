class Solution {
    public int countPyramids(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int[][] tes=new int[n][m];
        int res=0;;
        for(int i=n-1;i>=0;i--){
            for(int j=0;j<m;j++){
                if(grid[i][j]==0)
                    tes[i][j]=-1;
                else if(i==n-1 || j==0 || j==m-1)
                    tes[i][j]=0;
                else{
                    tes[i][j]=Math.min(tes[i+1][j-1],Math.min(tes[i+1][j],tes[i+1][j+1]))+1;
                    res+=tes[i][j];
                }
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==0)
                    tes[i][j]=-1;
                else if(i==0 || j==0 || j==m-1)
                    tes[i][j]=0;
                else{
                    tes[i][j]=Math.min(tes[i-1][j-1],Math.min(tes[i-1][j],tes[i-1][j+1]))+1;
                    res+=tes[i][j];
                }
            }
        }
        return res;
    }
}