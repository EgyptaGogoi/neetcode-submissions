class WordDictionary {
    class Node {
        Node links[] = new Node[26];
        boolean flag = false;
    }
    Node root;

    public WordDictionary() {
        root = new Node();
    }
    
    public void addWord(String word) {
        Node curr = root;
        for(int i = 0; i<word.length(); i++){
            char c = word.charAt(i);
            if(curr.links[c - 'a'] == null)
                curr.links[c - 'a'] = new Node();
            curr = curr.links[c-'a'];
        }
        curr.flag = true;
    }
    
    public boolean search(String word) {
       return  dfs(root, word, 0);
    }
    public boolean dfs(Node curr, String word, int index) {
        if(index == word.length())
            return curr.flag;
        
        char c = word.charAt(index);

        if(c == '.'){
            for(int i = 0; i<26; i++){
                if(curr.links[i] != null){
                    if(dfs(curr.links[i], word, index+1))
                        return true;
                }
            }
            return false;
        }

        if(curr.links[c - 'a'] == null)
            return false;

        curr = curr.links[c - 'a'];
        return dfs(curr, word, index + 1);
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna