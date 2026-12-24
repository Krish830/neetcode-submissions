class Solution {
    public int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int l = 0;
        int maxFreq = 0;
        int maxlength = 0;

        for (int r = 0; r < s.length(); r++) {
            int idx = s.charAt(r) - 'A';
            count[idx]++;
            maxFreq = Math.max(maxFreq, count[idx]);

            // Number of replacements needed = (window size) - (most frequent char count)
            while ((r - l + 1) - maxFreq > k) {
                count[s.charAt(l) - 'A']--;
                l++;
            }

            maxlength = Math.max(maxlength, r - l + 1);
        }

        return maxlength;
    }
}