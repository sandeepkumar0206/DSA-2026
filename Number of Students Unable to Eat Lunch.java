class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int c1=0,c2=0;
        for(int i:students){
            if(i==0){
                c1++;
            }
            else{
                c2++;
            }
        }
        for(int i:sandwiches){
            if(i==0){
                if(c1==0){
                    return c2;
                }
                c1--;
            }
            else{
                if(c2==0){
                    return c1;
                }
                c2--;
            }
        }
        return 0;
    }
}