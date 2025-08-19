package arrays;
// input intervals: [[1, 3], [2, 6], [8, 10], [15, 18]]
// output intervals: [[1, 6], [8, 10], [15, 18]]


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.SortedMap;

public class MergedIntervals {

    public static int[][] merge(int[][] intervals) {
        boolean[] merged = new boolean[intervals.length];
        List<int[]> result = new ArrayList<>();
        for (int i = 0 ; i < intervals.length ; i++) {
            if(merged[i]) {continue;}
            int start = intervals[i][0];
            int end = intervals[i][1];
            for(int j = 0; j < intervals.length ; j++) {
                if(i!= j && !merged[j]) {
                int[] current = intervals[j];
                if(current[0] <= end && current[1] >=start) {
                    start = Math.min(current[0], start);
                    end = Math.max(current[1], end);
                    merged[j] = true;
                }
            }
        }
            result.add(new int[]{start, end});
        }
        return result.toArray(new int[result.size()][]);
    }


    public static int[][] merged1(int[][] intervals) {
        if(intervals.length<=1 ) return intervals;
        Arrays.sort(intervals, (a, b) ->a[0]-b[0]);
        List<int[]> merged = new ArrayList<>();
        int[] current = intervals[0];

        for(int i = 1; i < intervals.length; i++) {
            int[] next = intervals[i];
            if(next[0] <= current[1]) {
                current[1] = Math.max(current[1], next[1]);
            }else{
                merged.add(current);
                current = next;
            }
        }
        merged.add(current);
        return merged.toArray(new int[merged.size()][2]);


    }




    public static void main(String[] args) {
        int [][] input = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        int [][] output = merge(input);
        int [][] output1 = merged1(input);
        for(int[] interval : output){
            System.out.println(Arrays.toString(interval));
        }
        for(int[] interval : output1){
            System.out.println(Arrays.toString(interval));
        }

    }
}
