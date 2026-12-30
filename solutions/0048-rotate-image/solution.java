class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;

        for(int i = 0; i < n;i++){
            for(int j = i + 1; j < n; j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        
        int m = 0;
        while(m< n){
            int left = 0;
            int right = n - 1;
            while(left < right){
                int temp = matrix[m][left];
                matrix[m][left] = matrix[m][right];
                matrix[m][right] = temp;
                left++;
                right--;
            }
            m++; 
        }
    }
}
