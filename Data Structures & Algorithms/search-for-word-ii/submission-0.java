class Solution {
    
    class TrieNode { 
        TrieNode[] children= new TrieNode[26];
        boolean isComplete;
        String word;
    }
    void insert(TrieNode root, String word) {
         TrieNode node= root; 
         for(char ch: word.toCharArray()) { 
            if(node.children[ch-'a']== null) { 
                node.children[ch-'a']=new TrieNode(); 
            }
            node=node.children[ch-'a'];
         }

         node.isComplete= true; 
         node.word=word;
    }
    private int[][] dir= {{1,0}, {-1,0}, {0,1}, {0,-1} };
       List<String> ans=new LinkedList<>();
    public void helper(char[][] board, int i, int j, TrieNode root)  { 
        
    
        int m=board.length; 
        int n=board[0].length;
         if(root==null) { 
            return;
        }
        if(i<0||j<0||i>=m||j>=n) { 
            return;
        }
        if( board[i][j]=='$'|| root.children[board[i][j]-'a']==null) { 
            return;
        }

        root= root.children[board[i][j]-'a']; 
        if(root.isComplete==true) { 
           ans.add(root.word); 
          
            root.isComplete= false;
        }
        
        char temp= board[i][j];
        board[i][j]='$' ;
        for(int[] d: dir) { 
            int new_i= i+d[0]; 
            int new_j= j+d[1];
            helper(board, new_i,new_j, root); 
        }
        board[i][j]= temp;
    }
    public List<String> findWords(char[][] board, String[] words) {
        
        int m=board.length; 
        int n=board[0].length; 
      
        TrieNode root= new TrieNode(); // initializing
        for(String word: words) { // adding all the words in TrieNode 
            insert(root, word); 

        }
        for(int i=0;i<m;i++) { 
            for(int j=0;j<n; j++) { 
                char ch= board[i][j];
                if(root.children[ch-'a']!=null){ 
                    helper(board, i,j,root); 
                }
            }
        }
        return ans;
    }

}
