class Solution {
    public List<Integer> zigzagTraversal(int[][] grid) {
        List<Integer>ans=new ArrayList<>();
        int n=grid.length,m=grid[0].length;
        boolean t=true;
        for(int i=0;i<n;i++){
            if(i%2==0){
                for(int j=0;j<m;j++){
                    if(t)ans.add(grid[i][j]);
                    t=!t;
                }
            }
            else{
                for(int j=m-1;j>=0;j--){
                    if(t)ans.add(grid[i][j]);
                    t=!t;
                }
            }
        }
        return ans;
    }
}