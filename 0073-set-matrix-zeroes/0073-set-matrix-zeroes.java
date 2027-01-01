class Solution {
    public void setZeroes(int[][] matrix) {
        ArrayList<int[]> list = new ArrayList<>();
        for(int i= 0; i< matrix.length; i++){
            for(int j = 0; j< matrix[0].length; j++){
                if(matrix[i][j] == 0){
                    list.add(new int[]{i,j});
                }
            }
        }
        for(int[] a : list){
            int row = a[0];
            int col = a[1];
            rc(row, col, matrix);
        }
    }
 void rc(int row, int col, int[][] matrix){
    for(int i = 0; i < matrix[0].length; i++){  // columns
        matrix[row][i] = 0;
    }
    for(int i = 0; i < matrix.length; i++){     // rows
        matrix[i][col] = 0;
    }  
    }
}