class Solution {
    public void getCombinationSum(int ind, int[] arr, int target, List<List<Integer>> ans, List<Integer> ls){
        if(ind == arr.length){
            if(target == 0){
                ans.add(new ArrayList<>(ls));
            }
            return ;
        }
        if(arr[ind]<=target){
            ls.add(arr[ind]);
            getCombinationSum(ind, arr, target-arr[ind], ans, ls);
            ls.remove(ls.size() -1);
        }
        getCombinationSum(ind+1, arr, target, ans, ls);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        getCombinationSum(0, candidates, target, ans, new ArrayList<>());
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna