/*
 * Problem #46: Permutations
 * Difficulty: Medium
 * Submission: Try 3
 * status: Accepted
 * Language: java
 * Date: 12/27/2026, 10:40:55 PM
 * Link: https://leetcode.com/problems/permutations/
 */

class Solution {
    public void swap (int a, int b, int[] arr){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    public void getPermutations(int ind, int[] arr, List<List<Integer>> ans){
        if(ind == arr.length){
            List<Integer> ds = new ArrayList<>();
            for (int num : arr) {
                ds.add(num);
            }
            ans.add(ds);
            return ;
        }
        for(int i = ind; i<arr.length; i++){
            swap(ind, i, arr);
            getPermutations(ind+1, arr, ans);
            swap(ind, i, arr);
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        getPermutations(0, nums, ans);
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
