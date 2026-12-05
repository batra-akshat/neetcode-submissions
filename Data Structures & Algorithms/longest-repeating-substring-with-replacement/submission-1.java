class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int ans = 0;
        Map<Character,Integer> mp = new HashMap<>();
        for(char i = 'A'; i <= 'Z'; i++){
            int start = 0, end = 0;
            int otherCnt = 0, res=0;
            while (end < n) {
                if(s.charAt(end) != i) {
                    otherCnt++;
                }
                while (otherCnt > k) {
                    if(s.charAt(start) !=i) {
                        otherCnt--;
                    }
                    start++;
                }
                res = Math.max(end-start+1, res);
                end++;
            }
            ans = Math.max(res, ans);
        }
        return ans;
    }
}