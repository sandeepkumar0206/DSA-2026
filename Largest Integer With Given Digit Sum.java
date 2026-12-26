class Solution {
    public int largestInteger(int n, int s) {
        if(s<0 || s>9*n){
            return -1;
        }
        int ans=0;
        for(int i=0;i<n;i++){
            int d=Math.min(s,9);
            ans=ans*10+d;
            s=Math.max(0,s-9);
        }
        return ans;
    }
}
// class Solution {
//     public int largestInteger(int n, int s) {
//         int start=0;
//         int end=(int)Math.pow(10,n)-1;
//         while(end>=start){
//             if(sum(end)==s){
//                 return end;
//             }
//             end--;
//         }
//         return -1;
//     }
//     public static int sum(int n){
//         int sum=0;
//         while(n!=0){
//             sum+=n%10;
//             n/=10;
//         }
//         return sum;
//     }
// }