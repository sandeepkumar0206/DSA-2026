class Solution {
    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        int ans=0,n=fruits.length,m=baskets.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(fruits[i]<=baskets[j]){
                    baskets[j]=0;
                    ans++;
                    break;
                }
            }
        }
        return n-ans;
    }
}