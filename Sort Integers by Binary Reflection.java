class Solution {
    public int[] sortByReflection(int[] nums) {
        int n=nums.length;
        Integer arr[]=new Integer[n];
        for(int i=0;i<n;i++){
            arr[i]=nums[i];
        }
        Arrays.sort(arr,(a,b)->{
            int aref=find(a);
            int bref=find(b);
            if(aref!=bref){
                return Integer.compare(aref,bref);
            }
            return Integer.compare(a,b);
        });
        for(int i=0;i<n;i++){
            nums[i]=arr[i];
        }
        return nums;
    }
    private int find(int x) {
        int rev=0;
        while(x>0) {
            rev=(rev<<1) | (x&1);
            x>>=1;
        }
        return rev;
    }
}