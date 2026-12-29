/*
0 - 1 Knapsack Problem
Solved
Difficulty: MediumAccuracy: 31.76%Submissions: 639K+Points: 4
Given two arrays, val[] and wt[], where each element represents the value and weight of an item respectively, and an integer W representing the maximum capacity of the knapsack (the total weight it can hold).

Put the items into the knapsack such that the total value obtained is maximum without exceeding the capacity W.
You can either include an item completely or exclude it entirely, fractional selection of items is not allowed.
Each item is available only once.
Examples :

Input: W = 4, val[] = [1, 2, 3], wt[] = [4, 5, 1]
Output: 3
Explanation: Choose the last item, which weighs 1 unit and has a value of 3.
Input: W = 3, val[] = [1, 2, 3], wt[] = [4, 5, 6] 
Output: 0
Explanation: Every item has a weight exceeding the knapsack's capacity (3).
Input: W = 5, val[] = [10, 40, 30, 50], wt[] = [5, 4, 2, 3] 
Output: 80
Explanation: Choose the third item (value 30, weight 2) and the last item (value 50, weight 3) for a total value of 80.
Constraints:

1 ≤ W, val.size(), val[i], wt[i] ≤ 103
wt.size() = val.size() */

import java.util.Arrays;

class Solution {

    static int[][] t = new int[1002][1002];

    public int knapsack(int W, int val[], int wt[]) {

        for (int i = 0; i < 1002; i++) {
            Arrays.fill(t[i], -1);
        }

        return solve(W, val, wt, val.length);
    }

    static int solve(int W, int val[], int wt[], int n) {

        if (n == 0 || W == 0) {
            return 0;
        }

        if (t[n][W] != -1) {
            return t[n][W];
        }

        if (wt[n-1] <= W) {

            return t[n][W] = Math.max(
                val[n-1] + solve(W - wt[n-1], val, wt, n-1),
                solve(W, val, wt, n-1)
            );
        }

        else {
            return t[n][W] = solve(W, val, wt, n-1);
        }
    }
}
