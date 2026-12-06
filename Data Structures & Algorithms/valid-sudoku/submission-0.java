class Solution {
    public boolean isValidSudoku(char[][] board) {
        
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]!='.'){
                    if(!func(i,j,board)){
                        return false;
                    }
                }
            }
        }
        return true;
    }
    public boolean func(int m,int n,char[][] board){
        char ch=board[m][n];
        for(int i=0;i<9;i++){
            if(i!=m && ch==board[i][n]){
                return false;
            }
            if(i!=n && ch==board[m][i]){
                return false;
            }
            int nr=3*(m/3)+i/3;
            int nc=3*(n/3)+i%3;
            if(m!=nr && n!=nc && board[nr][nc]==ch){
                return false;
            }
        }
            return true;
    }

}
