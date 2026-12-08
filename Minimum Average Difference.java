class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
        }
        int ans=-1;
        long min=Integer.MAX_VALUE,currSum=0;
        for(int i=0;i<n;i++){
            currSum+=nums[i];
            long left=currSum/(i+1);
            int rightcnt=n-i-1;
            long right=rightcnt==0 ? 0 : (sum-currSum)/rightcnt;
            long curr=Math.abs(left-right);
            if(curr<min){
                min=curr;
                ans=i;
            }
        }
        return ans;
    }
}


// class Solution {
//     public int minimumAverageDifference(int[] nums) {
//         int n=nums.length;
//         long arr[]=new long[n];
//         long sum=0;
//         for(int i=0;i<n;i++){
//             sum+=nums[i];
//             arr[i]=sum;;
//         }
//         long  ans=-1,min=Integer.MAX_VALUE;
//         for(int i=0;i<n;i++){
//             long left=arr[i]/(i+1);
//             int rightcnt=n-i-1;
//             long right=rightcnt==0 ? 0 : (arr[n-1]-arr[i])/rightcnt;
//             long curr=Math.abs(left-right);
//             if(curr<min){
//                 min=curr;
//                 ans=i;
//             }
//         }
//         return (int)ans;
//     }
// }