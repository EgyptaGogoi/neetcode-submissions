class Solution {
    public void getCombinationSum(int ind, int[] arr, int target, List<List<Integer>> ans, List<Integer> ls){

        if(target == 0){
            ans.add(new ArrayList<>(ls));
            return;
        }

        if(ind == arr.length || target < 0){
            return ;
        }
        
        if(arr[ind]<=target){
            ls.add(arr[ind]);
            getCombinationSum(ind+1, arr, target-arr[ind], ans, ls);
            ls.remove(ls.size()-1);
        }

        int next = ind + 1;
        while (next < arr.length && arr[next] == arr[ind]) {
            next++;
        }

        getCombinationSum(next, arr, target, ans, ls);
        
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);
        getCombinationSum(0, candidates, target, ans, new ArrayList<>());
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna