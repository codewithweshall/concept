package dynamic_programming;

public class MinimumCostOfClimbing {


    public static int minCost(int i, int[] cost) {
        if (i < 0) return 0;
        if (i == 0 || i == 1) return cost[i];
        return cost[i] + Math.min(minCost(i - 1, cost), minCost(i - 2, cost));
    }

    public static int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        return Math.min(minCost(n - 1, cost), minCost(n - 2, cost));
    }

    public static void main(String[] args) {
        int[] cost = {20, 15, 30, 5};
        System.out.println(minCostClimbingStairs(cost));
    }

}
