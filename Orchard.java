public class Orchard {

    static int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
    static int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

    public static int dfs(char[][] grid, boolean[][] visited, int i, int j) {
        int n = grid.length;
        int m = grid[0].length;

        visited[i][j] = true;
        int count = 1;

        // Explore all 8 directions
        for (int d = 0; d < 8; d++) {
            int ni = i + dx[d];
            int nj = j + dy[d];

            if (ni >= 0 && nj >= 0 && ni < n && nj < m &&
                    grid[ni][nj] == 'T' && !visited[ni][nj]) {
                count += dfs(grid, visited, ni, nj);
            }
        }
        return count;
    }

    public static void main(String[] args) {

        char[][] grid = {
                {'O','T','O','O'},
                {'O','T','O','T'},
                {'T','T','O','T'},
                {'O','T','O','T'}
        };

        int n = grid.length;
        int m = grid[0].length;

        boolean[][] visited = new boolean[n][m];

        System.out.print("Orchard Sizes: ");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == 'T' && !visited[i][j]) {
                    int size = dfs(grid, visited, i, j);
                    System.out.print(size + " ");
                }
            }
        }
        // Output: 5 3
    }
}