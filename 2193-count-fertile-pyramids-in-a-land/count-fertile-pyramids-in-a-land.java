class Solution {
    public int countPyramids(int[][] grid) {
      int m=grid.length,n=grid[0].length;
      int[][] reversed = new int[m][n];
      for (int i = 0; i < m; i++) {
         for (int j = 0; j < n; j++) {
           reversed[i][j] = grid[m - 1 - i][j];
          }
        }
    return pyramids(grid)+pyramids(reversed);
    }
    public int pyramids(int[][] grid)
    {
        int m=grid.length,n=grid[0].length,result=0;
        for(int i=1;i<m;i++)
        {
            for(int j=1;j<n-1;j++)
            {
                if(grid[i][j]!=0&&grid[i-1][j]!=0)
                {
                    grid[i][j]=Math.min(grid[i-1][j-1],grid[i-1][j+1])+1;
                    result += grid[i][j]-1;
                }
            }
        }
        return result;
    }
}