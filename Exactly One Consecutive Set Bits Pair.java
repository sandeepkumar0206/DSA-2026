class Solution {
    public boolean consecutiveSetBits(int n) {
        int cnt=0;
        int prev=0;
        while(n!=0){
            int d=n%2;
            if(d==1 && prev==1){
                cnt++;
            }
            prev=d;
            if(cnt==2){
                return false;
            }
            n/=2;
        }
        return cnt==1;
    }
}