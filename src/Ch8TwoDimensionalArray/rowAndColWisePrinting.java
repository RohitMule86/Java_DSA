package Ch8TwoDimensionalArray;
public class rowAndColWisePrinting {
    public static void main(String[] args) {
        //1 2
        //3 4
        //5 6
        int[][] arr = {{1,2},{3,4},{5,6}};
        int m = arr.length, n = arr[0].length;
        System.out.println("Rows count: "+m);
        System.out.println("Cols count: "+n);

//        Row wise printing
//        for (int i = 0; i < m; i++) {
//            for (int j = 0; j < n; j++) {
//                System.out.print(arr[i][j]+" ");
//            }
//        }

        //Cols wise printing that is transpose of a matrix
        for (int j = 0; j < n; j++) { //External will be cols
            for (int i = 0; i < m; i++) { //Internal will be rows
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();

        //Storing it in new matrix
        int[][] transpose = new int[n][m];
        for (int i = 0; i < n; i++) { //External will be cols
            for (int j = 0; j < m; j++) { //Internal will be rows
                transpose[i][j] = arr[j][i];
                System.out.print(transpose[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
