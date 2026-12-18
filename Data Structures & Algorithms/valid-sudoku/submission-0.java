class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Integer>[] rows = new HashSet[10];
        Set<Integer>[] cols = new HashSet[10];
        Set<Integer>[] box = new HashSet[10];
        for (int i = 0; i < 10; i++) {
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            box[i] = new HashSet<>();
        }
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                int num = board[i][j] - '0';
                if (board[i][j] == '.') {
                    continue;
                } else {
                    int k = (i / 3) * 3 + j / 3;
                    if (rows[i].contains(num) || cols[j].contains(num) || box[k].contains(num))
                        return false;
                    rows[i].add(num);
                    cols[j].add(num);
                    box[k].add(num);
                }
            }
        }
        return true;
    }
}
