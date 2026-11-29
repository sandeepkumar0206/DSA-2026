class Solution {
    public int[] maxProductPair(int[] nums, int target) {
        int n=nums.length;
        int max=Integer.MIN_VALUE;
        int a=-1,b=-1;
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]!=nums[j] && nums[i]+nums[j]==target && max<nums[i]*nums[j]){
                    max=nums[i]*nums[j];
                    a=i;
                    b=j;
                }
            }
        }
        int ans[]=new int[2];
        if(a!=-1 && b!=-1){
            ans[0]=nums[a]<nums[b] ? b :a;
            ans[1]=nums[a]<nums[b] ? a :b;
        }
        else{
            ans[0]=a;
            ans[1]=b;
        }
        return ans;
    }
}