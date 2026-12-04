class Solution {
    public int maxSubArray(int[] nums) {
        int curmax=nums[0];
        int curmin=nums[0];
        int max=nums[0];
        for(int i=1;i<nums.length;i++){
            int temp=Math.max(Math.max(curmax+nums[i],curmin+nums[i]),nums[i]);
        curmin=Math.min(Math.min(curmax+nums[i],curmin+nums[i]),nums[i]);
        curmax=temp;
        max=Math.max(curmax,max);
        }
        return max;
    }
}