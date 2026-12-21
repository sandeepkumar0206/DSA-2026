class Solution {
    public int minChanges(int n, int k) {
        int ans=0;
        while(n!=0 || k!=0){
            if((n&1)!=0 && (k&1)==0){
                ans++;
            }
            else if((n&1)==0 && (k&1)!=0){
                return -1;
            }
            k>>=1;
            n>>=1;
        }
        return ans;
    }
}

// 1110
// 1101
// 8421