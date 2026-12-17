class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
       int n = nums.length;
       Map<Integer, Integer> mp = new HashMap<>();
       int i = 0;
       int maxlen = 0;
       for(int j = 0 ; j < n; j++){
        mp.put(nums[j], mp.getOrDefault(nums[j], 0) + 1);
        while(mp.get(nums[j]) > k){
            mp.put(nums[i], mp.get(nums[i]) - 1);
            i++;
        }
        maxlen = Math.max(maxlen, j - i + 1);
       } 
       return maxlen;
    }
}