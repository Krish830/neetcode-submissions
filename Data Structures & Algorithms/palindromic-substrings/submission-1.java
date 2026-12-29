class Solution {
      public int countSubstrings(String s)  {
        int n = s.length();
        if (n == 0) {
            return 0;
        }

        int count=0;
        boolean[][] p = new boolean[n][n];

        for (int L = 1; L <= n; L++) {
            for (int i = 0; i + L - 1 < n; i++) {
                int j = i + L - 1;
                if (i == j) {
                    p[i][j] = true;
                } else if (i + 1 == j) {
                    p[i][j] = (s.charAt(i) == s.charAt(j));
                } else {
                    p[i][j] = (s.charAt(i) == s.charAt(j)) && p[i + 1][j - 1];
                }

                if (p[i][j]) {
                    count++;
                        }
            }
        }

        return count;
    }
}