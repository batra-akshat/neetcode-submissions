class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n-k+1];
        NavigableMap<Integer, Integer> mp = new TreeMap<>(Comparator.reverseOrder());
        for(int i=0;i<k;i++) {
            mp.put(nums[i], mp.getOrDefault(nums[i],0) + 1);
        }
        ans[0] = mp.firstKey();
        for(int i=k;i<n;i++) {
            int idxToRemove = i-k;
            mp.put(nums[idxToRemove], mp.get(nums[idxToRemove]) - 1);
            if(mp.get(nums[idxToRemove]) == 0) {
                mp.remove(nums[idxToRemove]);
            }
            mp.put(nums[i], mp.getOrDefault(nums[i],0) + 1);
            ans[i-k+1] = mp.firstKey();
        }
        return ans;
    }
}
