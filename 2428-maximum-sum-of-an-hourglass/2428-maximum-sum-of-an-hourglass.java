class Solution {
    public int maxSum(int[][] grid) {
        int r = grid.length;  
int c =grid[0].length;  
int sum=0,max=Integer.MIN_VALUE;
 
for(int i=0;i<r-2;i++){
    for(int j=0;j<c-2;j++){
        sum=grid[i][j]+grid[i][j+1]+grid[i][j+2]+grid[i+1][j+1]+grid[i+2][j]+grid[i+2][j+1]+grid[i+2][j+2];
        max=Math.max(sum,max);
    }
     sum=0;
}
return max;
    }
}