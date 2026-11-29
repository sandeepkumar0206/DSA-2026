class Solution {
    public int countDominantElements(int[] nums) {
        int ans=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            int t=0,k=0;
            if(i>0){
                k++;
                t+=nums[i-1];
            }
            if(i<n-1){
                k++;
                t+=nums[i+1];
            }
            if(k==0 || (long)nums[i]*k >= t){
                ans++;
            }
        }
        return ans;
    }
}