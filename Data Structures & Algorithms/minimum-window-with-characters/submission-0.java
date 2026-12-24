//AI

class Solution {
    public String minWindow(String s, String t) {
        if (s.length() == 0 || t.length() == 0 || s.length() < t.length()) {
            return "";
        }

        Map<Character, Integer> need = new HashMap<>();
        for (char c : t.toCharArray()) {
            need.put(c, need.getOrDefault(c, 0) + 1);
        }

        Map<Character, Integer> window = new HashMap<>();
        int required = need.size();
        int formed = 0;

        int l = 0;
        int minlength = Integer.MAX_VALUE;
        int sIndex = -1;

        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r);
            window.put(c, window.getOrDefault(c, 0) + 1);

            if (need.containsKey(c) && window.get(c).intValue() == need.get(c).intValue()) {
                formed++;
            }

            // Try shrinking from the left while the window is valid
            while (l <= r && formed == required) {
                int currentLen = r - l + 1;
                if (currentLen < minlength) {
                    minlength = currentLen;
                    sIndex = l;
                }

                char leftChar = s.charAt(l);
                window.put(leftChar, window.get(leftChar) - 1);
                if (need.containsKey(leftChar) && window.get(leftChar) < need.get(leftChar)) {
                    formed--;
                }
                l++;
            }
        }

        return sIndex == -1 ? "" : s.substring(sIndex, sIndex + minlength);
    }
}