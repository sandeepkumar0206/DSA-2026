class Solution {
    public int nearestDrone(int[][] drones, int[] target) {
        int ans=-1,min=Integer.MAX_VALUE;
        for(int k=0;k<drones.length;k++){
            int i[]=drones[k];
            int d=Math.abs(i[0]-target[0])+Math.abs(i[1]-target[1]);
            if(d<=i[2]){
                if(min>d){
                    ans=k;
                    min=d;
                }
            }
        }
        return ans;
    }
}