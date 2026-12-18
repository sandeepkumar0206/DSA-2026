class Solution {
    public double calculateTax(int[][] brackets, int income) {
        double ans=0;
        int prev=0;
        for(int[] i:brackets){
            int u=i[0];
            int p=i[1];
            if(income<=prev){
                break;
            }
            int currt=Math.min(income,u)-prev;
            ans+=currt*p/100.0;
            prev=u;
        }
        return ans;
    }
}