package graph;

// input n = 6 course label as 0 , 1, 2, 3, 4, 5
// [1, 0], [2,1 ],  [2, 5], [0, 3], [4, 3], [3, 5], [4, 5]
// output -> true

import java.util.ArrayList;
import java.util.List;

public class CourseScheduler {

    public  static boolean canFinishBruteForce(int numCourses, int[][] prereq) {
        List<List<Integer>> perms = new ArrayList<>();
        boolean[] used = new boolean[numCourses];
        backtrack(new ArrayList<>(), used, perms, numCourses);
        for (List<Integer> order : perms) {
            int[] pos = new int[numCourses];
            for (int i = 0; i < numCourses; i++) pos[order.get(i)] = i;
            boolean ok = true;
            for (int[] p : prereq) {
                if (pos[p[1]] >= pos[p[0]]) {
                    ok = false; break;
                }
            }
            if (ok) return true;
        }
        return false;
    }

    private static void backtrack(List<Integer> curr, boolean[] used,
                           List<List<Integer>> perms, int n) {
        if (curr.size() == n) {
            perms.add(new ArrayList<>(curr));
            return;
        }
        for (int i = 0; i < n; i++) {
            if (!used[i]) {
                used[i] = true;
                curr.add(i);
                backtrack(curr, used, perms, n);
                curr.remove(curr.size()-1);
                used[i] = false;
            }
        }
    }




    public static  boolean   canFinish(int n, int[][] prereq) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        for (int[] p : prereq) graph.get(p[1]).add(p[0]);

        int[] state = new int[n];  // 0=unv,1=visiting,2=done
        for (int i = 0; i < n; i++) {
            if (state[i] == 0 && hasCycle(i, graph, state))
                return false;
        }
        return true;
    }

    private static boolean hasCycle(int node, List<List<Integer>> g, int[] st) {
        st[node] = 1;
        for (int nei : g.get(node)) {
            if (st[nei] == 1) return true;
            if (st[nei] == 0 && hasCycle(nei, g, st)) return true;
        }
        st[node] = 2;
        return false;
    }

    public static void main(String[] args) {
        System.out.println(canFinish(6, new int[][]{{1,0},{2, 1}, {2, 5}
                ,{0, 3}, {4, 3}, {3, 5}, {4, 5}
        })); // true
        System.out.println(canFinishBruteForce(2, new int[][]{{1,0},{0,1}})); // false
    }




}
