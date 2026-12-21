class Solution {
    private String s1, s2;
    private int n, m;
    private boolean[][][] seen;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;

        n = s1.length();
        m = s2.length();

        seen = new boolean[n + 1][m + 1][2001];

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int d) {
        if (i == n && j == m)
            return d == 0;

        if (seen[i][j][d + 1000])
            return false;

        seen[i][j][d + 1000] = true;

        if (d <= 0 && i < n && Character.isDigit(s1.charAt(i))) {
            int v = 0;

            for (int k = i; k < n && Character.isDigit(s1.charAt(k)); k++) {
                v = v * 10 + s1.charAt(k) - '0';

                if (dfs(k + 1, j, d + v))
                    return true;
            }

            return false;
        }

        if (d >= 0 && j < m && Character.isDigit(s2.charAt(j))) {
            int v = 0;

            for (int k = j; k < m && Character.isDigit(s2.charAt(k)); k++) {
                v = v * 10 + s2.charAt(k) - '0';

                if (dfs(i, k + 1, d - v))
                    return true;
            }

            return false;
        }

        if (d > 0)
            return j < m && dfs(i, j + 1, d - 1);

        if (d < 0)
            return i < n && dfs(i + 1, j, d + 1);

        return i < n && j < m &&
               s1.charAt(i) == s2.charAt(j) &&
               dfs(i + 1, j + 1, 0);
    }
}