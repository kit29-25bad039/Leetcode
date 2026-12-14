class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int[] lis=new int[n];
        Arrays.fill(lis,1);
       int  max=0;
for(int i=1;i<n;i++){
    for(int j=0;j<i;j++){
        if(nums[j]<nums[i]){
            if(lis[j]+1>lis[i]){
                lis[i]=lis[j]+1;
            }
        }
    }
}
for(int i=0;i<n;i++){
    if(max<lis[i]){
        max=lis[i];
    }
}
return max;
    }
}