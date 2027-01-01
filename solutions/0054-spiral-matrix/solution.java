class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        ArrayList<Integer> arr = new ArrayList<>();

        int maxRow = matrix.length - 1;
        int maxCol = matrix[0].length - 1;

        int minRow = 0;
        int minCol = 0;

        while(minCol <= maxCol && minRow <= maxRow){

            // Traverse top row
            for(int i = minCol; i <= maxCol; i++){
                arr.add(matrix[minRow][i]);
            }
            minRow++;

            // Traverse right column
            for(int i = minRow; i <= maxRow; i++){
                arr.add(matrix[i][maxCol]);
            }
            maxCol--;

            // Traverse bottom row
            if(minRow <= maxRow){
                for(int i = maxCol; i >= minCol; i--){
                    arr.add(matrix[maxRow][i]);
                }
                maxRow--;
            }

            // Traverse left column
            if(minCol <= maxCol){
                for(int i = maxRow; i >= minRow; i--){
                    arr.add(matrix[i][minCol]);
                }
                minCol++;
            }
        }

        return arr;
    }
}
