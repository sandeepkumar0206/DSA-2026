class Solution {
    public int buttonWithLongestTime(int[][] events) {
        int max=0,ans=Integer.MAX_VALUE;
        int n=events.length;
        for(int i=0;i<n;i++){
            int currTime=events[i][1];
            if(i!=0){
                currTime-=events[i-1][1];
            }
            if(max<currTime){
                max=currTime;
                // System.out.print(max);
                ans=events[i][0];
            }
            else if(max==currTime){
                ans=Math.min(ans,events[i][0]);
            }
        }
        return ans;
    }
}