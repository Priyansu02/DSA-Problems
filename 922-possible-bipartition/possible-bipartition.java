class Solution {
    public boolean possibleBipartition(int n, int[][] arr) {
        HashMap<Integer,ArrayList<Integer>> map=new HashMap<>();
        for(int i=1;i<=n;i++){
            map.put(i,new ArrayList<>());
        }
        for(int i=0;i<arr.length;i++){
            int u=arr[i][0];
            int v=arr[i][1];
            map.get(u).add(v);
            map.get(v).add(u);
        }
        int[] color=new int[n];
        Arrays.fill(color,-1);
        for(int i=1;i<=n;i++){
            if(color[i-1]!=-1){
                continue;
            }
            Queue<Integer> q=new LinkedList<>();
            q.add(i);
            color[i-1]=0;
            while(!q.isEmpty()){
            int curr=q.poll();
           
            for(int nbrs:map.get(curr)){
                if(color[nbrs-1]==-1){
                    color[nbrs-1]=1-color[curr-1];
                    q.add(nbrs);
                }
                else if(color[nbrs-1]==color[curr-1]){
                    return false;
                }
            }
            }
        }
        return true;

        
       




    }
}