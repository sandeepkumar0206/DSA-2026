class Solution {
    public int minimumChairs(String s) {
        int cnt=0;int max=0;
        for(char ch:s.toCharArray()){
            if(ch=='E'){
                if(max==cnt){
                    max++;
                    cnt++;
                }
                else{
                    cnt++;
                }g
            }
            else{
                cnt--;
                cnt=Math.max(0,cnt);
            }
        }
        return max;
    }
}