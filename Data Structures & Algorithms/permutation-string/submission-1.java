class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] fs1 = new int[26];
        int[] fs2 = new int[26];
        for(int i = 0; i< s1.length(); i++) {
            fs1[s1.charAt(i) - 'a']++;
        }
        int l = 0, r = 0;
        while (r < s2.length()) {
            fs2[s2.charAt(r) -'a']++;
            while (!isArrayAGreaterOrEqual(fs1, fs2)) {
                fs2[s2.charAt(l) -'a']--;
                l++;
            }
            if(isArrayEqual(fs1, fs2)) {
                return true;
            }
            r++;
        }
        return false;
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
