class Solution {
    public int residuePrefixes(String s) {
        HashSet<Character>set=new HashSet<>();
        int ans=0;
        for(int i=0;i<s.length();i++){
            set.add(s.charAt(i));
            if((i+1)%3==set.size()){
                ans++;
            }
        }
        return ans;
    }
}