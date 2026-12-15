class Solution {
    public int sumOfGoodIntegers(int n, int k) {
        int s=Math.max(1,n-k);
        int e=n+k;
        int sum=0;
        for(int x=s;x<=e;x++){
            if((n & x)==0){
                sum+=x;
            }
        }
        return sum;
    }
}