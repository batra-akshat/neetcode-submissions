class Solution {
    public String minWindow(String s, String t) {
        int[] ft = new int[70];
        int[] fs = new int[70];
        if(s.length() < t.length()) return "";
        for(int i = 0; i< t.length(); i++) {
            ft[t.charAt(i) - 'A']++;
        }
        int l = 0, r = 0;
        int start = 0, len = Integer.MAX_VALUE;
        while (r < s.length()) {
            fs[s.charAt(r) -'A']++;
            while (isArrayAGreaterOrEqual(fs, ft)) {
                fs[s.charAt(l) -'A']--;
                if(r-l + 1 < len) {
                    len = r - l + 1;
                    start = l;
                }
                l++;
            }
            r++;
        }
        if(len == Integer.MAX_VALUE) return "";
        return s.substring(start, start+len);
    }

    private boolean isArrayAGreaterOrEqual(int[] a, int[] b) {
        if(a.length!=b.length) return false;
        for(int i=0;i<a.length;i++) {
            if(a[i] < b[i]) {
                return false;
            }
        }
        return true;
    }

    private boolean isArrayEqual(int[] a, int[] b) {
        if(a.length!=b.length) return false;
        for(int i=0;i<a.length;i++) {
            if(a[i] != b[i]) {
                return false;
            }
        }
        return true;
    }
}