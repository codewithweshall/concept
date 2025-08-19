package two_D_arrays;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class RottenOranges {

    final static int ROTTEN = 2;
    final static int FRESH = 1;
    final static int EMPTY = 0;
    static int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public static int findTotalTimeToRottenBox(int[][] box) {
        if (box.length == 0 || box[0].length == 0) return 0;

        Queue<int[]> queue = new LinkedList<>();
        int freshOranges = 0;

        // Count fresh oranges and enqueue all rotten oranges
        for (int row = 0; row < box.length; row++) {
            for (int col = 0; col < box[0].length; col++) {
                if (box[row][col] == ROTTEN) {
                    queue.offer(new int[]{row, col});
                }
                if (box[row][col] == FRESH) {
                    freshOranges++;
                }
            }
        }

        int time = 0;

        // BFS traversal level by level
        while (!queue.isEmpty() && freshOranges > 0) {
            int size = queue.size();  // all rotten oranges for this minute
            for (int i = 0; i < size; i++) {
                int[] currentOrange = queue.poll();
                int row = currentOrange[0];
                int col = currentOrange[1];

                for (int[] direction : directions) {
                    int nextRow = row + direction[0];
                    int nextCol = col + direction[1];

                    // Valid cell check
                    if (nextRow >= 0 && nextRow < box.length && nextCol >= 0 && nextCol < box[0].length
                            && box[nextRow][nextCol] == FRESH) {
                        box[nextRow][nextCol] = ROTTEN;
                        freshOranges--;
                        queue.offer(new int[]{nextRow, nextCol});
                    }
                }
            }
            time++; // increment minute after processing one level
        }

        return freshOranges == 0 ? time : -1;
    }

    public static void main(String[] args) {
        int[][] box = {
                {2, 1, 1, 0, 0},
                {1, 1, 1, 0, 0},
                {0, 1, 1, 1, 0},
                {0, 1, 0, 0, 1}
        };
        System.out.println("Total time to rot all oranges: " + findTotalTimeToRottenBox(box));
        for (int[] b : box) {
            System.out.println(Arrays.toString(b));
        }
    }
}