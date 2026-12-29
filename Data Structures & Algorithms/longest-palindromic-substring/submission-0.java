class Solution {
    public String longestPalindrome(String s) {
        int n=s.length();
        String res="";
        for(int i=0;i<n;i++) { 
            for(int j=i;j<n;j++){ 
                if(check(s,i,j)) { 
                    if(j - i + 1 > res.length()) {
                        res= s.substring(i,j+1); 
                    }
                }
            }
        }
        return res;
    }

    public boolean check(String s, int i, int j) { 
        if(i>=j) { 
            return true;
        }
        if(s.charAt(i)==s.charAt(j)) { 
            return check(s, i+1,j-1);
        }
        return false; 
    }
}