class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] can = new boolean[128][128];
        for (char[] m : mappings) {
            can[m[0]][m[1]] = true;
        }

        int n = s.length(), mLen = sub.length();
        for (int i = 0; i + mLen <= n; i++) {
            boolean ok = true;
            for (int j = 0; j < mLen; j++) {
                char a = sub.charAt(j);
                char b = s.charAt(i + j);
                if (a == b) continue;
                if (!can[a][b]) {
                    ok = false;
                    break;
                }
            }
            if (ok) return true;
        }
        return false;
    }
}