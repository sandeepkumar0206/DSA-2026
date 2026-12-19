class Solution {
    public int maxDigitRange(int[] nums) {
        int max=0,n=nums.length,ans=0;
        for(int k=0;k<n;k++){
            int ci=10,co=0;
            int i=nums[k];
            while(i!=0){
                int d=i%10;
                ci=Math.min(ci,d);
                co=Math.max(co,d);
                i/=10;
            }
            int currmax=co-ci;
            if(k==0){
                max=currmax;
                ans+=nums[k];
                continue;
            }
            if(max==currmax){
                ans+=nums[k];
            }
            else if(max<currmax){
                max=currmax;
                ans=nums[k];
            }
        }
        return ans;
    }
}