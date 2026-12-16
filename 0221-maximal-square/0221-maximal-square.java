class Solution {
    public int maximalSquare(char[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        for(int i = 1; i<m; i++){
            for(int j = 1; j<n; j++){
                int top = matrix[i-1][j] - '0';
                int left = matrix[i][j-1] - '0';
                int dig = matrix[i-1][j-1] - '0';

                if(matrix[i][j] == '1'){
                    int side = 1 + Math.min(top , Math.min(left , dig));
                    matrix[i][j] = (char)(side + '0');
                }

            }
        }

        int largest = 0;

        for(int i = 0; i<m; i++){
            for(int j = 0; j<n; j++){
                int val = matrix[i][j] - '0';

                if(val > largest){
                    largest = val;
                }
            }
        }
        

        return largest * largest;
    }
}