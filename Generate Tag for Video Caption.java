class Solution {
    public String generateTag(String caption) {
        StringBuilder sb=new StringBuilder("#");
        boolean cnt=true;
        for(String s:caption.split(" ")){
            if(s.length()==0){
                continue;
            }
            if(cnt){
                char ch=Character.toLowerCase(s.charAt(0));;
                sb.append(ch);
                sb.append(s.substring(1).toLowerCase());
                cnt=false;
            }
            else{
                char ch=Character.toUpperCase(s.charAt(0));;
                sb.append(ch);
                sb.append(s.substring(1).toLowerCase());
            }
        }
        int max=Math.min(sb.length(),100);
        return sb.toString().substring(0,max);
    }
}