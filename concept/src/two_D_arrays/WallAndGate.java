package two_D_arrays;

import java.util.LinkedList;
import java.util.Queue;

public class WallAndGate {
    final static String EMPTY = "INF";
    final static String WALL = "-1";
    final static String GATE = "0";

    static int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public static void fillDistancesBFS(String[][] space) {
        int rows = space.length;
        int cols = space[0].length;
        Queue<int[]> queue = new LinkedList<>();

        // Add all gates to the queue
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (space[r][c].equals(GATE)) {
                    queue.offer(new int[]{r, c});
                }
            }
        }

        // BFS from all gates
        int distance = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            distance++;
            for (int i = 0; i < size; i++) {
                int[] current = queue.poll();
                for (int[] dir : directions) {
                    int newRow = current[0] + dir[0];
                    int newCol = current[1] + dir[1];
                    if (newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols
                            && space[newRow][newCol].equals(EMPTY)) {
                        space[newRow][newCol] = String.valueOf(distance);
                        queue.offer(new int[]{newRow, newCol});
                    }
                }
            }
        }
    }

    public static void printSpace(String[][] space) {
        for (String[] row : space) {
            for (String cell : row) {
                System.out.print(String.format("%4s", cell));
            }
            System.out.println();
        }
        System.out.println();
    }




    public static void dfsFindDistance(String[][] space, int row, int col, int distance) {
        if (row < 0 || row >= space.length || col < 0 || col >= space[0].length) return;
        if (space[row][col].equals(WALL) || space[row][col].equals(GATE)) return;
        if (!space[row][col].equals(EMPTY) && Integer.parseInt(space[row][col]) <= distance) return;

        space[row][col] = String.valueOf(distance);

        for (int[] dir : directions) {
            dfsFindDistance(space, row + dir[0], col + dir[1], distance + 1);
        }
    }




    public static void findDistancesDFS(String[][] space) {
        for (int r = 0; r < space.length; r++) {
            for (int c = 0; c < space[0].length; c++) {
                if (space[r][c].equals(GATE)) {
                    for (int[] dir : directions) {
                        dfsFindDistance(space, r + dir[0], c + dir[1], 1);
                    }
                }
            }
        }
    }




    public static void main(String[] args) {
        String[][] exampleBFS = {
                {EMPTY, WALL, GATE, EMPTY},
                {EMPTY, EMPTY, EMPTY, WALL},
                {EMPTY, WALL, EMPTY, WALL},
                {GATE, WALL, EMPTY, EMPTY}
        };


        System.out.println("🔹 Example 1:");
        fillDistancesBFS(exampleBFS);
        printSpace(exampleBFS);
        String[][] exampleDFS = {
                {EMPTY, WALL, GATE, EMPTY},
                {EMPTY, EMPTY, EMPTY, WALL},
                {EMPTY, WALL, EMPTY, WALL},
                {GATE, WALL, EMPTY, EMPTY}
        };


        System.out.println("🔹 Example 1:");
        findDistancesDFS(exampleDFS);
        printSpace(exampleDFS);

        String[][] example2 = {
                {EMPTY, EMPTY, EMPTY},
                {WALL, GATE, EMPTY},
                {EMPTY, EMPTY, EMPTY}
        };

        String[][] example3 = {
                {GATE, WALL},
                {WALL, EMPTY}
        };



        System.out.println("🔹 Example 2:");
        fillDistancesBFS(example2);
        printSpace(example2);

        System.out.println("🔹 Example 3:");
        fillDistancesBFS(example3);
        printSpace(example3);
    }
}