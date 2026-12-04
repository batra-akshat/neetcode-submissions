class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.isEmpty()) return 0;
        int ans = 0;
        int start = 0, end = 0;
        Map<Character, Integer> mp = new HashMap<>();
        while (end < s.length()) {
            mp.put(s.charAt(end), mp.getOrDefault(s.charAt(end),0) + 1);
            while(mp.get(s.charAt(end)) >1) {
                mp.put(s.charAt(start), mp.getOrDefault(s.charAt(start),0) - 1);
                start++;
            }
            ans = Math.max(ans, end - start +1);
            end++;
        }
        return ans;
    }
}
