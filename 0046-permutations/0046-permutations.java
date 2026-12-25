class Solution {
    // sc: O(1) solution
    public void swap(int i, int j, int arr[]){
        int t = arr[i];
        arr[i] = arr[j];
        arr[j] = t;
    }

    public void getPermutations(int ind, int [] arr, List<List<Integer>> ans){
        if(ind == arr.length){
            List<Integer> ls = new ArrayList<>();
            for (int num : arr) {
                ls.add(num);
            }
            ans.add(ls);
            return;
        }
        for(int i = ind; i< arr.length; i++){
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