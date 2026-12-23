class Solution {
    public boolean hasMatch(String s, String p) {
        int n=p.length();
        int idx=-1;
        for(int i=0;i<n;i++){
            if(p.charAt(i)=='*'){
                idx=i;
                break;
            }
        }
        String pre=p.substring(0,idx);
        String suffix=p.substring(idx+1);
        int preidx=s.indexOf(pre);
        if(preidx==-1){
            return false;
        }
        int sufidx=s.substring(preidx+pre.length()).indexOf(suffix);
        if(sufidx==-1){
            return false;
        }
        return true;
    }
}