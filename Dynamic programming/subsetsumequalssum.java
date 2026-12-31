/*
Given an array of positive integers arr[] and a value sum, find if there is a subset of arr[] with sum equal to given sum. 

Examples:

Input: arr[] = [3, 34, 4, 12, 5, 2], sum = 9
Output: true 
Explanation: Here there exists a subset with target sum = 9, 4+3+2 = 9.
Input: arr[] = [3, 34, 4, 12, 5, 2], sum = 30
Output: false
Explanation: There is no subset with target sum 30.
Input: arr[] = [1, 2, 3], sum = 6
Output: true
Explanation: The entire array can be taken as a subset, giving 1 + 2 + 3 = 6. */

class Solution {
    static boolean isSubsetSum(int arr[], int sum) {
        int n = arr.length;

        boolean[][] ans = new boolean[n+1][sum+1];

        for(int i = 0; i <= n; i++) {
            for(int j = 0; j <= sum; j++) {

                if(j == 0) {
                    ans[i][j] = true;
                }
                else if(i == 0) {
                    ans[i][j] = false;
                }
                else if(arr[i-1] <= j) {

                    ans[i][j] =
                        ans[i-1][j-arr[i-1]] ||
                        ans[i-1][j];
                }
                else {
                    ans[i][j] = ans[i-1][j];
                }
            }
        }

        return ans[n][sum];
    }
}
