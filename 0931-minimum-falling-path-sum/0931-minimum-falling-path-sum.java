class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int dp[][] =new int[matrix.length][matrix.length];
        for(int i = 0 ; i < matrix[0].length ; i++){
            dp[0][i]= matrix[0][i];
        }
        for(int i = 1; i< matrix.length; i++){
            for(int j = 0; j< matrix.length; j++){
                if(j == 0){
                    dp[i][j] = Math.min(
                        matrix[i][j] + dp[i-1][j],
                        matrix[i][j] + dp[i-1][j+1]
                    );
                }
                else if(j == matrix.length-1){
                      dp[i][j] = Math.min(
                        matrix[i][j] + dp[i-1][j],
                        matrix[i][j] + dp[i-1][j-1]
                    );
                }
                else{
                    dp[i][j]=
                    Math.min(matrix[i][j] + dp[i-1][j] ,Math.min(matrix[i][j] + dp[i-1][j+1], matrix[i][j] + dp[i-1][j-1]));
                }
            }
        }
        int ans = Integer.MAX_VALUE;
        for(int i = 0 ; i < matrix.length; i++){
            ans = Math.min(ans, dp[matrix.length-1][i]);
        }
        return ans;
    }
}