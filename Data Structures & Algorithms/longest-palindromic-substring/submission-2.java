class Solution {
    public String longestPalindrome(String s) {
        int n= s.length(); 
        String res="";
        boolean[][] p=new boolean[n][n];
        for(int L=1; L<=n;L++){ 
            for(int i=0;i+L-1<n;i++){ 
                int j=i+L-1;
                if(i==j){ 
                 p[i][j]=true;
                }
                else if(i+1==j) { 
                    if(s.charAt(i)==s.charAt(j)){ 
                        p[i][j]=true;
                    }
                }else {
                    p[i][j]= s.charAt(i)==s.charAt(j) && p[i+1][j-1];
                }
                if(p[i][j]) { 
                if(j-i+1>res.length()){ 
                    res=s.substring(i,j+1);
                }
            }
            }
        }
        return res;
    }
}
