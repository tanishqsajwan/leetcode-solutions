class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        int[][] distance = new int[n][n];
        for(int i = 0 ; i < n ; i++){
            Arrays.fill(distance[i], Integer.MAX_VALUE);
            distance[i][i]=0;
        }
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];
           distance[u][v] = w; 
           distance[v][u] = w;
        }

        for(int via = 0 ; via < n ; via++){
            for(int i = 0 ; i < n ; i++){
                for(int j = 0 ; j < n ; j++){
                    if(distance[i][via] != Integer.MAX_VALUE && distance[via][j] != Integer.MAX_VALUE){
                        distance[i][j]=Math.min(distance[i][j] ,distance[i][via]+distance[via][j]);
                    }
                }
            }
        }
        int result = -1 ; 
        int mincount= Integer.MAX_VALUE;
        for(int i = 0 ; i < n ; i++){
            int count=0;
            for(int j = 0 ; j < n ; j++){
                if(i != j && distance[i][j] <= distanceThreshold){count++;}
               
                } if(count <= mincount){
                    mincount = count;
                    result = i;
            }
        }
        return result;
    }
}