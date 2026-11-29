class Solution {
    public int minAbsoluteDifference(int[] nums) {
        int n=nums.length;
        int min=Integer.MAX_VALUE;
        int a=-1,b=-1;
        for(int i=0;i<n;i++){
            if(nums[i]==1){
                a=i;
                if(b!=-1){
                    min=Math.min(Math.abs(a-b),min);
                }
            }
            if(nums[i]==2){
                b=i;
                if(a!=-1){
                    min=Math.min(Math.abs(a-b),min);
                }
            }
        }
        return min==Integer.MAX_VALUE ? -1 : min;
    }
}