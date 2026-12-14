class Solution {
    public int numberOfAlternatingGroups(int[] colors) {
        int ans=0,n=colors.length;
        for(int i=0;i<n;i++){
            int l=colors[(i-1+n)%n];
            int r=colors[(i+1)%n];
            if(colors[i]!=l && colors[i]!=r){
                ans++;
            }
        }
        return ans;
    }
}