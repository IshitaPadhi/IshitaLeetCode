class Solution {
    public boolean isCycleDFS(int src,boolean vis[],boolean recPath[],int[][] edges){
        vis[src]=true;
        recPath[src]=true;
        //to extract adj nodes
        for(int i=0;i<edges.length;i++){
            int v=edges[i][0];
            int u=edges[i][1];
            if(u==src){
                //2 cases if not visited
                if(!vis[v]){
                    if(isCycleDFS(v,vis,recPath,edges)){
                        return true;
                    }
                }else if(recPath[v]){//neigh is visited and also in the recPath that means cycle exists and we return true
                    return true;
                }
            }
        }
       recPath[src]=false;
       return false;
    }
    public boolean canFinish(int n, int[][] edges) {
        boolean vis[]=new boolean[n];
        Arrays.fill(vis,false);
        boolean recPath[]=new boolean[n];
        Arrays.fill(recPath,false);
        for(int i=0;i<n;i++){
            if(!vis[i]){
                if(isCycleDFS(i,vis,recPath,edges)){
                    return false;
                }
            }
        }
        return true;
    }
}