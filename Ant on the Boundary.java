class Solution {
    public int returnToBoundaryCount(int[] nums) {
        int curr=0,ans=0;
        for(int i:nums){
            curr+=i;
            if(curr==0){
                ans++;
            }
        }
        return ans;
    }
}