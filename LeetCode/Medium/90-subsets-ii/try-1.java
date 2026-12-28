/*
 * Problem #90: Subsets II
 * Difficulty: Medium
 * Submission: Try 1
 * status: Accepted
 * Language: java
 * Date: 12/26/2026, 4:14:31 PM
 * Link: https://leetcode.com/problems/subsets-ii/
 */

class Solution {
    public void getSubsets(int ind, List<Integer> ds, int[] arr, List<List<Integer>> ans){
        ans.add(new ArrayList<>(ds));
        for(int i = ind; i<arr.length; i++){
            if(i!=ind && arr[i]== arr[i-1])
            // insert itself or should be same as previous one
                continue;
            ds.add(arr[i]);
            getSubsets(i+1, ds, arr, ans);
            ds.remove(ds.size()-1);
        }
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        getSubsets(0, new ArrayList<>(), nums, ans);
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
