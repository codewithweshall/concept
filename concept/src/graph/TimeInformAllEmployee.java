   package graph;

// input n -> 8
// employee unique id list -> 0, 1, 2, 3, 4, 5, 6, 7
// employee manger list where head will have value as -1 because not having any manager to head example head id = 4
// manager id list -> 2, 2, 4, 6, -1, 4, 4, 5
// inform time 0, 0, 4, 0, 7, 3, 6, 0
// max time required to convey information to everyone in graph
// output numOfMinute = 13

/*

Test 1:
n = 1
headId = 0
managers= -1
inform time = 0
output = 0

*/


/*

Test 2:
n = 7
headId = 6
managers= 1, 2, 3, 4, 5, 6, -1
inform time = 0, 6, 5, 4, 3, 2, 1
output = 21

*/

   import java.util.ArrayList;
   import java.util.List;
   import java.util.Scanner;

   public class TimeInformAllEmployee {
       static List<List<Integer>> subs;
       static int[] informTime;


       public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), headID = sc.nextInt();
        int[] manager = new int[n];
        informTime = new int[n];

        for (int i = 0; i < n; i++) {
            manager[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            informTime[i] = sc.nextInt();
        }
        sc.close();

        // Build adjacency list of subordinates
        subs = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            subs.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            if (manager[i] != -1) {
                subs.get(manager[i]).add(i);
            }
        }

        // DFS from headID
        int totalTime = dfs(headID);
        System.out.println(totalTime);
    }

    // Returns the time to inform this node's whole subtree
    private static int dfs(int id) {
        int maxChildTime = 0;
        for (int child : subs.get(id)) {
            // compute time for each subordinate subtree
            int childTime = dfs(child);
            maxChildTime = Math.max(maxChildTime, childTime);
        }
        // add current node's informTime
        return informTime[id] + maxChildTime;
    }


}
