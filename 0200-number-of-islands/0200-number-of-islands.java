
class Solution {
    public static void dfs(char[][] mat,int r,int c){
 int n=mat.length;
        int m=mat[0].length;
        if(r<0||c<0||r>=n||c>=m||mat[r][c]=='0') {
            return;
        }
        mat[r][c]='0';
        dfs(mat,r,c-1);
        dfs(mat,r-1,c);
        dfs(mat,r,c+1);
        dfs(mat,r+1,c);
    }
    public int numIslands(char[][] grid) {

        int cnt=0;

        int r=grid.length;
        int c=grid[0].length;

        for(int i=0;i<r;i++) {
            for(int j=0;j<c;j++) {
                if(grid[i][j]=='1') {
                    dfs(grid,i,j);
                    cnt++;
                }
            }
        }

        return cnt;
    }
}
