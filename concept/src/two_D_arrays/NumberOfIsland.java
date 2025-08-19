package two_D_arrays;

import java.util.LinkedList;
import java.util.Queue;

public class NumberOfIsland {



    public static int numIslandsDFS(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int rows = grid.length;
        int cols = grid[0].length;
        int islands = 0;

        // Iterate through each cell
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == '1') {
                    islands++;
                    dfsnumsIslands(grid, i, j);
                }
            }
        }
        return islands;
    }

    private static void dfsnumsIslands(char[][] grid, int i, int j) {
        // Check bounds and if cell is water or visited
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] != '1') {
            return;
        }

        // Mark as visited by changing to '0'
        grid[i][j] = '0';

        // Explore all four directions
        dfsnumsIslands(grid, i - 1, j); // Up
        dfsnumsIslands(grid, i + 1, j); // Down
        dfsnumsIslands(grid, i, j - 1); // Left
        dfsnumsIslands(grid, i, j + 1); // Right
    }


    public static int numIslandsBFS(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int rows = grid.length;
        int cols = grid[0].length;
        int islands = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == '1') {
                    islands++;
                    bfsNumsOfIsland(grid, i, j);
                }
            }
        }
        return islands;
    }

    private static void bfsNumsOfIsland(char[][] grid, int i, int j) {
        int rows = grid.length;
        int cols = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{i, j});
        grid[i][j] = '0'; // Mark as visited

        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}}; // Up, down, left, right

        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int row = cell[0], col = cell[1];

            for (int[] dir : directions) {
                int newRow = row + dir[0];
                int newCol = col + dir[1];

                if (newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols &&
                        grid[newRow][newCol] == '1') {
                    queue.offer(new int[]{newRow, newCol});
                    grid[newRow][newCol] = '0'; // Mark as visited
                }
            }
        }
    }






    public static int  numIslandsWithoutValueChanges(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int islands = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == '1' && !visited[i][j]) {
                    islands++;
                    dfsWithoutValueChanges(grid, visited, i, j);
                }
            }
        }
        return islands;
    }

    private static void dfsWithoutValueChanges(char[][] grid, boolean[][] visited, int i, int j) {
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length ||
                grid[i][j] != '1' || visited[i][j]) {
            return;
        }

        visited[i][j] = true;

        dfsWithoutValueChanges(grid, visited, i - 1, j); // Up
        dfsWithoutValueChanges(grid, visited, i + 1, j); // Down
        dfsWithoutValueChanges(grid, visited, i, j - 1); // Left
        dfsWithoutValueChanges(grid, visited, i, j + 1); // Right
    }



public static void main(String[] args) {
        char[][] grid = {
                {'1', '1', '1', '1', '0'},
                {'1', '1', '0', '1', '0'},
                {'1', '1', '0', '0', '1'},
                {'0', '0', '0', '1', '1'}
        };
    System.out.println(numIslandsWithoutValueChanges(grid));
        System.out.println(numIslandsDFS(grid));
    char[][] grid2 = {
            {'1', '1', '1', '1', '0'},
            {'1', '1', '0', '1', '0'},
            {'1', '1', '0', '0', '1'},
            {'0', '0', '0', '1', '1'}
    };
        System.out.println(numIslandsBFS(grid2));

    }
}

