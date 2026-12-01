class Solution {
    public boolean isMiddleElementUnique(int[] nums) {
        int n=nums.length;
        if(n==1){
            return true;
        }
        int cnt=0;
        int mid=nums[n/2];
        for(int i:nums){
            if(i==mid){
                cnt++;
            }
        }
        return cnt==1;
    }
}