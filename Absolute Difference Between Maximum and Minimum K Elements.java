class Solution {
    public int absDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int n=nums.length;
        int sum=0;
        for(int i=0;i<k;i++){
            sum+=nums[n-i-1];
            sum-=nums[i];
        }
        return sum;
    }
}