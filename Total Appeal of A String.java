class Solution {
    public long appealSum(String s) {
        int n=s.length();
        long ans=0;
        // for(int i=0;i<n;i++){
        //     boolean[] arr=new boolean[26];
        //     int d=0;
        //     for(int j=i;j<n;j++){
        //         int idx=s.charAt(j)-'a';
        //         if(!arr[idx]){
        //             arr[idx]=true;
        //             d++;
        //         }
        //         ans+=d;
        //     }
        // }
        int arr[]=new int[26];
        Arrays.fill(arr,-1);
        for(int i=0;i<n;i++){
            int idx=s.charAt(i)-'a';
            ans+=(long)(i-arr[idx])*(n-i);
            arr[idx]=i;
        }

        return ans;
    }
}