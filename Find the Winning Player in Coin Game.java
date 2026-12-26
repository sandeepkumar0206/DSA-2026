class Solution {
    public String winningPlayer(int x, int y) {
        int min=Math.min(x,y/4);
        return min%2!=0 ? "Alice" : "Bob";
        // int cnt=0;
        // while(x>0 && y>3){
        //     cnt++;
        //     x--;
        //     y-=4;
        // }
        // return cnt%2!=0 ? "Alice" : "Bob";
    }
}