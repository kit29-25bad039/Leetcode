class Solution {
    public int maxProduct(int[] nums) {
        int cur;
        int curmax=nums[0];
        int curmin=nums[0];
        int max=nums[0];
        for(cur=1;cur<nums.length;cur++){
        
            int temp=Math.max(Math.max(curmax*nums[cur],curmin*nums[cur]),nums[cur]);
            curmin=Math.min(Math.min(curmax*nums[cur],curmin*nums[cur]),nums[cur]);
            curmax=temp;
            max=Math.max(temp,max);
        }
        return max;
    }
}