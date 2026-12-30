class Solution {
    public int numDecodings(String s) {
        int n = s.length();
        if (n == 0 || s.charAt(0) == '0') {
            return 0;
        }

        int prev2 = 1; // ways to decode empty prefix ""
        int prev1 = 1; // ways to decode first character (guaranteed != '0')

        for (int i = 2; i <= n; i++) {
            int curr = 0;

            // Single-digit decode (1-9)
            char one = s.charAt(i - 1);
            if (one != '0') {
                curr += prev1;
            }

            // Two-digit decode (10-26)
            int two = (s.charAt(i - 2) - '0') * 10 + (one - '0');
            if (two >= 10 && two <= 26) {
                curr += prev2;
            }

            if (curr == 0) {
                return 0; // Invalid sequence (e.g., "00" or "30")
            }

            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }
}