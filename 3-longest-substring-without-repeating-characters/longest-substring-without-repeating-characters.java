class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] last = new int[128];          // last index + 1 of each ASCII char
        int best = 0, left = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            left = Math.max(left, last[c]); // jump past the previous occurrence
            best = Math.max(best, right - left + 1);
            last[c] = right + 1;
        }
        return best;
    }
}