class Solution {
    public int minRotations(String s) {
        int cnt=0;
        char prev='0';
        for(char ch:s.toCharArray()){
            int dist=Math.abs(ch-prev);
            cnt+=Math.min(dist,10-dist);
            prev=ch;
        }
        return cnt;
    }
}