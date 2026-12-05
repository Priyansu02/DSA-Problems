class Solution {
    public int closedIsland(int[][] board) {
        int n=board.length;
        int m=board[0].length;

        //top
       for(int i=0;i<m; i++){
        if(board[0][i]==0)dfs(board,0,i,n,m);
       }
       //right
        for(int i=0;i<n;i++){
           if(board[i][m-1] == 0) dfs(board,i,m-1,n,m);
        }

        //bottom
        for(int i=0;i<m;i++){
           if(board[n-1][i] == 0) dfs(board,n-1,i,n,m);
        }

        //left
        for(int i=0;i<n;i++){
           if(board[i][0] == 0) dfs(board,i,0,n,m);
        }

        int count =0;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(board[i][j]== 0){
                    count++;
                    dfs(board,i,j,n,m);
                }
            }
        }

        return count;
    }

    public static void dfs(int board[][],int row,int col,int n,int m){
        board[row][col]=1;

        int delRow[]={-1,0,1,0};
        int delCol[]={0,1,0,-1};

        for(int i=0;i<4;i++){
            int r=row+delRow[i];
            int c=col+ delCol[i];

            if(r<n &&r>=0 && c<m && c>=0){
                if(board[r][c]==0){
                    dfs(board,r,c,n,m);
                }
            }
        }
    }
}