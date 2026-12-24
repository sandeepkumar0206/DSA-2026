class Solution {
    public int isWinner(int[] player1, int[] player2) {
        int n=player1.length;
        int cnt1=0,cnt2=0;
        for(int i=0;i<n;i++){
            if(i-1>=0 && player1[i-1]==10 || i-2>=0 && player1[i-2]==10){
                cnt1+=2*player1[i];
            }
            else{
                cnt1+=player1[i];
            }
            if(i-1>=0 && player2[i-1]==10 || i-2>=0 && player2[i-2]==10){
                cnt2+=2*player2[i];
            }
            else{
                cnt2+=player2[i];
            }
        }
        if(cnt1==cnt2){
            return 0;
        }
        else if(cnt1>cnt2){
            return 1;
        }
        return 2;
    }
}