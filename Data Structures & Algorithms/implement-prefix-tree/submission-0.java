class PrefixTree {
    class TrieNode { 
        boolean isComplete; 
        TrieNode[] children;
        TrieNode() { 
            isComplete=false;
            children =new TrieNode[26];
        }

    }
    TrieNode root;
    public PrefixTree() {
         root=new TrieNode();
    }

    public void insert(String word) {
        TrieNode node= root; 
        for(char ch: word.toCharArray()) { 
            if(node.children[ch-'a']==null ) { 
                node.children[ch-'a']= new TrieNode();
            }
            node= node.children[ch-'a'];
        }
        node.isComplete= true;

    }

    public boolean search(String word) {
        TrieNode node= root; 
        for(char ch: word.toCharArray() ) { 
            if(node.children[ch-'a']==null) { 
                return false;
            }
            node=node.children[ch-'a'];
        }
        return  node.isComplete; 

    }

    public boolean startsWith(String prefix) {
        TrieNode node= root; 
        for(char ch: prefix.toCharArray() ) { 
            if(node.children[ch-'a']==null) { 
                return false;
            }
            node=node.children[ch-'a'];
        }
        return  true; 

    }
}
