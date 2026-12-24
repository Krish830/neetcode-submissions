class Solution {
    public boolean isAnagram(String s, String t) {
        int m=s.length(); 
        int n=t.length(); 


        if(m==n)
        {
            
        char[] a= s.toCharArray();
        char[] b= t.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        String s1= new String(a);
        String s2= new String(b);
        if(s1.equals(s2))
        {
            return true;
        }
        return false;
        

        }
        
        else return false;

    }
}
