public class Main {

    public static boolean searchKey(int[][] matrixArr, int key) {
        for (int i = 0; i < matrixArr.length; i++) {
            for (int j = 0; j < matrixArr[0].length; j++) {
                if (matrixArr[i][j] == key) {
                    System.out.println("Found at cell (" + i + "," + j + ")");
                    return true;
                };
            };
        };
        return false;
    };

    public static void main(String[] args) {

        int matrix[][] = {
                {
                        3, 4, 5, 6, 7, 8, 9
                },
                {
                        7, 3, 9, 2, 0, 5, 3
                },
                {
                        10, 20, 30, 40, 50, 60, 80
                },
                {
                        8, 78, 45, 67, 23, 45, 56, 
                },
        };

        int n = matrix.length;
        int m = matrix[0].length;

        // Scanner sc = new Scanner(System.in);
        // for(int i = 0; i < n; i++){
        // for(int j = 0; j < m; j++){
        // matrix[i][j] = sc.nextInt();
        // }
        // }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        searchKey(matrix, 9);
    };
};
