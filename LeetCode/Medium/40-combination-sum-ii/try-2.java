/*
 * Problem #40: Combination Sum II
 * Difficulty: Medium
 * Submission: Try 2
 * status: Accepted
 * Language: java
 * Date: 12/27/2026, 1:51:26 PM
 * Link: https://leetcode.com/problems/combination-sum-ii/
 */

class Solution {
    public void getSum(int ind, int[] arr, int target, List<Integer> ds, List<List<Integer>> ans){
        if(target == 0){
            ans.add(new ArrayList<>(ds));
            return ;
        }
        if(ind == arr.length){
            return ;
        }
        if(arr[ind]<=target){
            ds.add(arr[ind]);
            getSum(ind+1, arr, target-arr[ind], ds, ans);
            ds.remove(ds.size()-1);
        }
        int next = ind+1;
        while(next<arr.length && arr[next]== arr[ind]){
            next++;
        }
        getSum(next, arr, target, ds, ans);
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        getSum(0, candidates, target, new ArrayList<>(), ans);
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
