class Solution {
    public int[][] findFarmland(int[][] land) {
        int col = land[0].length;
        int row = land.length;
       
        List<int[]> outerList = new ArrayList<>();
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if(land[i][j] == 1){
                    int r = i;
                    int c = j;

                    while(r+1<row && land[r+1][c] == 1){
                        r++;
                    }
                    while(c+1<col && land[r][c+1] == 1){
                        c++;
                    }

                    outerList.add(new int[]{i, j, r, c});

                    // Mark the rectangle as visited
                    for (int x = i; x <= r; x++) {
                        for (int y = j; y <= c; y++) {
                            land[x][y] = 0;
                        }
                    }
                }
            }
        }
        return outerList.toArray(new int[0][]);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna