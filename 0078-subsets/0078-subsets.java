class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        ans.add(new ArrayList<>());
        
        for(int i =0; i<nums.length; i++){
            int size = ans.size();
              for (int j = 0; j < size; j++) {
                List<Integer> ls = new ArrayList<>(ans.get(j));
                ls.add(nums[i]);
                ans.add(ls);
            }
        }
        return ans;
    }
}

// - from first ele to last ele in ans + nums[i]

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna