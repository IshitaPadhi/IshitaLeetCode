class Solution {
    public boolean isCycleDFS(int src,boolean vis[],boolean recPath[],int edges[][]){
        vis[src]=true;
        recPath[src]=true;
        for(int i=0;i<edges.length;i++){
            int v=edges[i][0];
            int u=edges[i][1];
            if(u==src){
                if(!vis[v]){
                    if(isCycleDFS(v,vis,recPath,edges)){
                        return true;
                    }
                }else if(recPath[v]){
                    return true;
                }
            }
        }
        recPath[src]=false;
        return false;
    }
    public void TopoSort(int src,boolean vis[],Stack<Integer>st,int edges[][]){
        vis[src]=true;
        for(int i=0;i<edges.length;i++){
            int v=edges[i][0];
            int u=edges[i][1];
            if(u==src){
                if(!vis[v]){
                    TopoSort(v,vis,st,edges);
                }
            }
        }
        st.push(src);
    }
    public int[] findOrder(int n, int[][] edges) {
        boolean vis[]=new boolean[n];
        boolean recPath[]=new boolean[n];
        int ans[]=new int[n];
        for(int i=0;i<n;i++){
            if(!vis[i]){
                if(isCycleDFS(i,vis,recPath,edges)){
                    return new int[]{};//ans is empty as cycle exists
                }
            }
        }
        //topological sorting
        Stack<Integer> st=new Stack<>();
        Arrays.fill(vis,false); //reset the visited array
        for(int i=0;i<n;i++){
            if(!vis[i]){
                TopoSort(i,vis,st,edges);
            }
        }
        int idx=0;
        while(!st.isEmpty()){
            ans[idx]=st.pop();
            idx++;
        }
      
        return ans;
    }
}