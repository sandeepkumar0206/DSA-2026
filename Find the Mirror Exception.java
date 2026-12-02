class Solution {
    public int findMirrorException(int[] nums) {
        int n=nums.length;
        HashSet<Integer>set=new HashSet<>();
        for(int i:nums){
            set.add(i);
        }
        for(int i:nums){
            int r=rev(i);
            if(!set.contains(r)){
                return i;
            }
        }
        return -1;
    }
    public static int rev(int num){
        int r=0;
        while(num>0) {
            r=r*10+num%10;
            num/=10;
        }
        return r;
    }
}