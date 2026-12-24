class Solution {
    public boolean isPalindrome(String s) {
      
        int str=0;
        int end= s.length()-1;
        while(str < end)
        {
            if(!isAlphaNum(s.charAt(str)))
            {
                str++;
                continue;
            }
            if(!isAlphaNum(s.charAt(end)))
            {
                end--;
                continue;
            }
            if(Character.toLowerCase(s.charAt(str))!= Character.toLowerCase(s.charAt(end)))
            {
                return false;

            }
            str++;
            end--;
        }
        return true;
    }
     boolean isAlphaNum(char ch)
        {
            if(ch>='0' && ch<='9' || Character.toLowerCase(ch) >='a' && Character.toLowerCase(ch) <='z'){
                return true;
            }
            return false;
        }

}



