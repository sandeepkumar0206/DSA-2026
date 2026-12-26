class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length;
        int arr[]=new int[n+2];
        for(int i[]:edges){
            arr[i[0]]++;
            arr[i[1]]++;
            if(arr[i[0]]==n){
                return i[0];
            }
            if(arr[i[1]]==n){
                return i[1];
            }
        }
        return -1;
    }
}