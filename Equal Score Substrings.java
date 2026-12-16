class Solution {
    public boolean scoreBalance(String s) {
        int n=s.length();
        int[] pre=new int[n];
        int[] suf=new int[n];
        for (int i=0;i<n;i++){
            int val=(s.charAt(i)-'a')+1;
            pre[i]=(i==0?val:pre[i-1]+val);
        }
        for (int i=n-1;i>=0;i--){
            int val=(s.charAt(i)-'a')+1;
            suf[i]=(i==n-1?val:suf[i+1]+val);
        }

        for(int i=0;i<n-1;i++){
            if(pre[i]==suf[i+1]) 
                return true;
        }
        return false;
    }
}