class Node {
    Node links[] = new Node[26];
    boolean flag = false;

    public boolean containsKey(char c){
        if(links[c - 'a'] != null)
            return true;
        return false;
    }

    public void put(char c, Node node){
        links[c - 'a'] = node;
    }

    public Node get(char c){
        return links[c - 'a'];
    }

    public void setEnd(){
        flag = true;
    }

    public boolean isEnd(){
        return flag;
    }
    
}

class Trie {
    Node root;
    public Trie() {
        root = new Node();
    }
    
    //tc -> O(len)
    public void insert(String word) {
        Node curr = root;
        for(int i =0; i< word.length(); i++){
            char c = word.charAt(i);
            if(!curr.containsKey(c))
                curr.put(c, new Node());
            curr = curr.get(c);
        }
        curr.setEnd();
    }
    
    // tc -> O(len)
    public boolean search(String word) {
        Node curr = root;
        for(int i =0; i< word.length(); i++){
            char c = word.charAt(i);
            if(!curr.containsKey(c))
                return false;
            curr = curr.get(c);
        }
        return curr.isEnd();
    }
    
    // tc -> O(prefix len)
    public boolean startsWith(String prefix) {
        Node curr = root;
        for(int i =0; i< prefix.length(); i++){
            char c = prefix.charAt(i);
            if(!curr.containsKey(c))
                return false;
            curr = curr.get(c);
        }
        return true;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna