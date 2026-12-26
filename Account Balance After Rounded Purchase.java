class Solution {
    public int accountBalanceAfterPurchase(int purchaseAmount) {
        int r=purchaseAmount%10;
        int c=purchaseAmount/10;
        c*=10;
        if(r<5){
            c+=0;
        }
        else{
            c+=10;
        }
        return 100-c;
    }
}