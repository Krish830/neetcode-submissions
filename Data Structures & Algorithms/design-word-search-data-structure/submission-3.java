class WordDictionary {

     class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isComplete;
    }

     TrieNode root;

    public WordDictionary() {
        root= new TrieNode();
    }

    public void addWord(String word) {
        TrieNode node=root;
        for(char ch: word.toCharArray()) { 
            if(node.children[ch-'a']==null) { 
                node.children[ch-'a']= new TrieNode();
            }
            node=node.children[ch-'a'];
        }
        node.isComplete= true;
    }

    public boolean search(String word) {
      return  helper(root, 0, word); 
        

    }

    public boolean helper( TrieNode node, int index, String word) { 
        
        if(node==null ) { 
            return false;
        }

        if(index==word.length()) { 
           return node.isComplete; 
        }
       
        char ch=word.charAt(index); 
        if(ch=='.') { 
            for(TrieNode child: node.children) { 
                if(child!=null && helper(child, index+1, word)) { 
                    return true;
                }
            }
            return false; 
        } 
        return helper(node.children[ch-'a'], index+1, word);



    }
}
