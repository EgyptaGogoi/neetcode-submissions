class Solution {
    private static class Node {
        Node links[] = new Node[26];
        int flag = -1;
    }
    Node root = new Node();
    List<String> ans = new ArrayList<>();
    int rows, cols;

    void addWords(String word, int flag){
        Node curr = root;
        for(int i =0; i<word.length(); i++){
            char c = word.charAt(i);
            if(curr.links[c-'a'] == null)
                curr.links[c-'a'] = new Node();
            curr = curr.links[c-'a'];
        }
        curr.flag = flag;
    }

    public List<String> findWords(char[][] board, String[] words) {
        cols = board[0].length;
        rows = board.length;

        for(int i = 0; i<words.length; i++)
            addWords(words[i], i);

        for(int i = 0; i<rows; i++){
            for(int j =0; j<cols; j++){
                dfs(i,j, board, root, words);
            }
        }       
        return ans;
    
    }

    void dfs(int r, int c, char[][] board, Node curr, String[] words){
        
        if(r<0 || c<0 || r >= rows || c >= cols || board[r][c] == '#')
            return ;

        char temp = board[r][c];
       
        if(curr.links[temp-'a'] == null )
            return ;

        curr = curr.links[temp-'a'];


        if (curr.flag != -1) {
            ans.add(words[curr.flag]);
            curr.flag = -1;
        }

        board[r][c] = '#';

        dfs(r-1, c, board, curr, words);
        dfs(r+1, c, board, curr, words); 
        dfs(r, c+1, board, curr, words);
        dfs(r, c-1, board, curr, words);

        board[r][c] = temp;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna