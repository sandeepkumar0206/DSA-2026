class Solution {
    public boolean hasTrailingZeros(int[] nums) {
        boolean b=false;
        for(int i:nums){
            boolean curr=(i&1)==0;
            if(curr){
                if(b){
                    return true;
                }
                else{
                    b=true;
                }
            }
        }
        return false;
    }
}