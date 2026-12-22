class NeighborSum {
    int n;
    int arr[][];

    public NeighborSum(int[][] grid) {
        n=grid.length;
        arr=grid;
        // arr=new int[n][n];
        // for(int i=0;i<n;i++){
        //     for(int j=0;j<n;j++){
        //         arr[i][j]=grid[i][j];
        //     }
        // }
    }
    
    public int adjacentSum(int value) {
        int ans=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(arr[i][j]==value){
                    ans+=i-1>=0? arr[i-1][j]:0;
                    ans+=i+1<n? arr[i+1][j]:0;
                    ans+=j+1<n? arr[i][j+1]:0;
                    ans+=j-1>=0? arr[i][j-1]:0;
                    break;
                }
            }
        }
        return ans;
    }
    public int diagonalSum(int value) {
        int ans=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(arr[i][j]==value){
                    ans+=i-1>=0 && j-1>=0? arr[i-1][j-1]:0;//1
                    ans+=i-1>=0 && j+1<n? arr[i-1][j+1]:0;//1
                    ans+=j+1<n && i+1<n? arr[i+1][j+1]:0;//4
                    ans+=j-1>=0 && i+1<n? arr[i+1][j-1]:0;
                    break;
                }
            }
        }
        return ans;
    }
}

/**
 * Your NeighborSum object will be instantiated and called as such:
 * NeighborSum obj = new NeighborSum(grid);
 * int param_1 = obj.adjacentSum(value);
 * int param_2 = obj.diagonalSum(value);
 */