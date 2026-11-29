class Solution {
    public int countSpecialIntegers(int[] nums) {
        int arr[]=new int[101];
        int l=nums[0],n=nums.length,cnt=0;
        arr[l]++;
        for(int i=1;i<n;i++){
            if(l!=nums[i]){
                l=nums[i];
                arr[nums[i]]++;
            }
        }
        for(int i:arr){
            if(i==1){
                cnt++;
            }
        }
        return cnt;
    }
}