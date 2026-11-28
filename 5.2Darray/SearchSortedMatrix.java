public class SearchSortedMatrix {
    public static boolean searchSortedMatrix(int matrix[][], int key) {
        // int row = 0;
        // int col = matrix.length - 1;
        // while (row < matrix.length && col >= 0) {
        //     if (matrix[row][col] == key) {
        //         System.out.println("Fount key at (" + row + "," + col + ")");
        //         return true;
        //     } else if (key < matrix[row][col]) {
        //         col--;
        //     } else {
        //         row++;
        //     }
        // }

        int col = 0;
        int row = matrix.length -1;

        while (col < matrix.length && row >= 0) {
            if(key == matrix[row][col]){
                System.out.println("Fount key at (" + row + "," + col + ")");
                return true;
            }else if(key < matrix[row][col]){
                row--;
            }else {
                col++;
            }

        }

        System.out.println("key not found!");
        return false;
    }

    public static void main(String[] args) {
        int key = 40;
        int matrix[][] = {
                { 10, 20, 30, 40 },
                { 15, 25, 35, 45 },
                { 27, 29, 37, 48 },
                { 32, 33, 39, 50 }
        };

        searchSortedMatrix(matrix, key);
    }
}
