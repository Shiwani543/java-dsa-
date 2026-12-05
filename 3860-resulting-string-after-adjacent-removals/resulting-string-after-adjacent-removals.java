class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            int n = sb.length();
            if (n > 0) {
                char top = sb.charAt(n - 1);
                int diff = Math.abs(top - c);
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(n - 1);
                    continue;
                }
            }
            sb.append(c);
        }
        return sb.toString();
        
    }
}