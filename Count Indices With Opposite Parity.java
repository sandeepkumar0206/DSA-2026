class Solution {
    public int[] countOppositeParity(int[] nums) {
        int n=nums.length;
        int ans[]=new int [n];
        int o=0,e=0;
        for(int i=n-1;i>=0;i--){
            boolean a=nums[i]%2==0;
            if(a){
                ans[i]=o;
                e++;
            }
            else{
                ans[i]=e;
                o++;
            }
        }
        return ans;
    }
}
// class Solution {
//     public int[] countOppositeParity(int[] nums) {
//         int n=nums.length;
//         int ans[]=new int [n];
//         for(int i=0;i<n-1;i++){
//             boolean a=nums[i]%2==0;
//             int cans=0;
//             for(int j=i+1;j<n;j++){
//                 if(a!=(nums[j]%2==0)){
//                     cans++;
//                 }
//             }
//             ans[i]=cans;
//         }
//         return ans;
//     }
// }