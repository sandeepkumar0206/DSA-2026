class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            map.put(nums[i],map.getOrDefault(nums[i],i));
        }
        for(int i[]:operations){
            // int ele=i[0];
            // int elerep=i[1];
            int idx=map.remove(i[0]);
            nums[idx]=i[1];
            map.put(i[1],map.getOrDefault(i[1],idx));
        }
        return nums;
    }
}