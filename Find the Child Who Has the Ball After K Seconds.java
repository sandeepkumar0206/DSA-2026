class Solution {
    public int numberOfChild(int n, int k) {
        int d=k/(n-1);//give dir if even then for otherwise back
        // n-1 sec to each end 
        // System.out.print(d);
        int r=k%(n-1);
        if(d%2==0){
            return r;
        }
        else{
            return n-r-1;
        }
    }
}