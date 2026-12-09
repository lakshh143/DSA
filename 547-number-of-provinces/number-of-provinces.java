class Solution {
    public int findCircleNum(int[][] adj) {
        int n=adj.length;
        boolean[] vis=new boolean[n];
        int count=0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                bfs(i,vis,adj);
                count++;
            }
        }
        return count;
    }
    public static void bfs(int i,boolean[] vis,int[][] adj){
        int n=adj.length;
        vis[i]=true;
            for(int j=0;j<n;j++){
                if(adj[i][j]==1 && vis[j]==false){
                    bfs(j,vis,adj);
                }
            }
        }
    }
