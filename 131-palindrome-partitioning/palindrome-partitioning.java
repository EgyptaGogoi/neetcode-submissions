class Solution {
    public boolean isPalindrome(String s, int l, int r){
        while(l<=r){
            if(s.charAt(l) != s.charAt(r))
                return false;
            l++;
            r--;
        }
        return true;
    }
    public void getPalindrome(String s, int partIn, List<String> substr, List<List<String>> ans){
        if(partIn == s.length()){
            ans.add(new ArrayList<>(substr));
            return ;
        }
        for(int i = partIn; i< s.length(); i++){
            if(isPalindrome(s, partIn, i)){
                substr.add(s.substring(partIn, i+1));
                getPalindrome(s, i+1, substr, ans);
                substr.remove(substr.size()-1);
            }
        }
    }
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        getPalindrome(s, 0, new ArrayList<>(), ans);
        return ans;
    }
}