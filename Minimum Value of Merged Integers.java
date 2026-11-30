class Solution {
    public int minMergedInteger(int[] nums) {
        int ans=Integer.MAX_VALUE;
        int n=nums.length;
        for(int i=0;i<n;i+=2){
            int a=nums[i];
            int b=nums[i+1];
            int curr=Integer.parseInt(""+a+b);
            ans=Math.min(ans,curr);
        }
        return ans;
    }
}