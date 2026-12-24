class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set= new HashSet<>();
        int n= s.length();  // size of the string
        int longest=0; // max length of the substring
        int left= 0;
        int right=0;
       while(right<n) {
         
         char c= s.charAt(right);
          while(set.contains(c)) { 

            set.remove(s.charAt(left));
            left++;
          }
          set.add(c);
          longest= Math.max(longest, right-left+1);
          right++;
       }

       return longest;



    }
}
