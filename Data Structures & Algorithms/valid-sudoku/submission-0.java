class Solution {
    public boolean isValidSudoku(char[][] board) {
        int n = 9;

        HashSet<Character>[] row = new HashSet[n];
        HashSet<Character>[] column = new HashSet[n];
        HashSet<Character>[] box = new HashSet[n];

        for (int r=0; r<n; r++){
            row[r] = new HashSet<Character>();
            column[r] = new HashSet<Character>();
            box[r] = new HashSet<Character>();
        }

        for(int r=0; r<n; r++){
            for(int c=0; c<n; c++){
            
            char val = board[r][c];
            
            if(val == '.'){
                continue;
            }

            if(row[r].contains(val)){
                return false;
            }
            row[r].add(val);

            if(column[c].contains(val)){
                return false;
            }
            column[c].add(val);

            int index = (r/3) * 3 + (c/3);
            if(box[index].contains(val)){
                return false;
            }
            box[index].add(val);
            }
        }
        return true;
    }
}
