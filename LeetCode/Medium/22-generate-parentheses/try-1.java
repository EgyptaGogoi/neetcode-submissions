/*
 * Problem #22: Generate Parentheses
 * Difficulty: Medium
 * Submission: Try 1
 * status: Accepted
 * Language: java
 * Date: 12/28/2026, 4:55:58 PM
 * Link: https://leetcode.com/problems/generate-parentheses/
 */

class Solution {
    public void getParenthese(int open, int close, int n, StringBuffer ds, List<String> ans){
        if(open == n && close == n){
            ans.add(ds.toString());
            return ;
        }

        if(open < n){
            ds.append('(');
            getParenthese(open + 1, close, n, ds, ans);
            ds.deleteCharAt(ds.length() -1);
        }

        if(close < open){
            ds.append(')');
            getParenthese(open, close+1, n, ds, ans);
            ds.deleteCharAt(ds.length() -1);
        }
    }

    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        getParenthese(0, 0, n, new StringBuffer(), ans);
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
