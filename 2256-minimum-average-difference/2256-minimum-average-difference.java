class Solution {
    public int minimumAverageDifference(int[] nums) {
      long[] pref = new long[nums.length];
      int n = nums.length;
      pref[0] = nums[0];
      for(int i =1;i<nums.length;i++){
        pref[i] = pref[i-1]+nums[i];
      }  
      long ans =Integer.MAX_VALUE;
      int idx =0;
      for(int i =0;i<nums.length;i++){
        long bef = (pref[i])/(i+1);
        long aft =0;
        if(i != n-1) aft = (pref[n-1] - pref[i])/(n-i-1);
        long diff = Math.abs(aft-bef);

            if (diff < ans) {
                ans = diff;
                idx = i;
            }
      }
      return ans==Integer.MAX_VALUE?0:idx;


    }
}