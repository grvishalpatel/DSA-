/*(
416. Partition Equal Subset Sum
Solved
Medium
Topics
premium lock icon
Companies
Given an integer array nums, return true if you can partition the array into two subsets such that the sum of the elements in both subsets is equal or false otherwise.

 

Example 1:

Input: nums = [1,5,11,5]
Output: true
Explanation: The array can be partitioned as [1, 5, 5] and [11].
Example 2:

Input: nums = [1,2,3,5]
Output: false
Explanation: The array cannot be partitioned into equal sum subsets.
 

Constraints:

1 <= nums.length <= 200
1 <= nums[i] <= 100) */
class Solution {
    public boolean canPartition(int[] nums) {
        
        int n=nums.length;
        int sum= 0;
        for(int i=0;i<n;i++){
    sum=sum+nums[i];
    }
    if(sum%2!=0) return false ;
    else {
         int target = sum/2;
         boolean[][] ans = new boolean[n+1][target+1];
         for(int i=0;i<=n;i++){
            for(int j=0;j<=target;j++){
                if(j==0) ans[i][j]=true;
                else if(i==0) ans[i][j]=false;
                else if(nums[i-1]<=j){
                    ans[i][j] = ans[i-1][j-nums[i-1]] || ans[i-1][j];
                }
                else {
                    ans[i][j] = ans[i-1][j];
                }
            }
         }
         return ans[n][target];

    }
}}