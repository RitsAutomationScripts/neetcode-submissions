class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<String> seen = new HashSet<String>();
        for(int r =0;r< 9;r++){
            for(int c=0;c< 9;c++){
                char val = board[r][c];
                if(val == '.'){
                    continue;
                }
                String col = val +"row"+ c;
                String row = val +"col"+r;
                String rc = val +"r"+ (c/3) +"c"+ (r/3);

                if(!seen.add(col) || !seen.add(row) || !seen.add(rc)){
                    return false;
                }



            }
        }
    return true;
        
    }
}
