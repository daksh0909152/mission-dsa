
class Solution {
    public int[][] findFarmland(int[][] land) {

        List<int[]> list = new ArrayList<>();

        int m = land.length;
        int n = land[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {

                    int row = i;
                    int col = j;

                    // Find bottom-right corner
                    while (row + 1 < m && land[row + 1][j] == 1) {
                        row++;
                    }

                    while (col + 1 < n && land[i][col + 1] == 1) {
                        col++;
                    }

                    list.add(new int[]{i, j, row, col});

                    // Mark visited cells
                    for (int r = i; r <= row; r++) {
                        for (int c = j; c <= col; c++) {
                            land[r][c] = 0;
                        }
                    }
                }
            }
        }

        return list.toArray(new int[list.size()][]);
    }
}
