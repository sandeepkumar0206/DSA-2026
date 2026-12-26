class Solution {
    public List<Integer> mostVisited(int n, int[] rounds) {
        List<Integer>ans=new ArrayList<>();
        int arr[]=new int[n];
        arr[rounds[0]-1]++;
        for(int i=1;i<rounds.length;i++){
            int s=rounds[i-1];
            int e=rounds[i];
            while(s!=e){
                s=(s%n)+1;
                arr[s-1]++;
            }
        }
        int max=0;
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
                ans=new ArrayList<>();
                ans.add(i+1);
            }
            else if(arr[i]==max){
                ans.add(i+1);
            }
        }
        return ans;
    }
}