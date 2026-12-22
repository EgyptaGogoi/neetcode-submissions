class Solution {
    public int minDeletion(String s, int k) {
        int[] uni = new int[26];
        for(char c: s.toCharArray()){
            uni[c - 'a']++;
        }

        Arrays.sort(uni);

        int ans = 0;
        for(int i = 0; i<26-k; i++){
            ans+=uni[i];
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna