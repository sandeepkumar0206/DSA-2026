class Solution {
    public int[] scoreValidator(String[] events) {
        int s=0,c=0;
        for(String i:events){
            if(i.equals("W")){
                c++;
                if(c==10){
                    break;
                }
            }
            else if(i.equals("NB")){
                s++;
            }
            else if(i.equals("WD")){
                s++;
            }
            else{
                s+=i.charAt(0)-'0';
            }
        }
        return new int[]{s,c};
    }
}