////By PW Skills - Raghav Garg Sir
////package TwoDimensionalArray;
////public class spiralPrint
////{
////    //Function for swapping
////    public static void print(int[][] arr)
////    {
////        int m = arr.length, n = arr[0].length;
////        for (int i = 0; i < m; i++)
////        {
////            for (int j = 0; j < n; j++)
////            {
////                System.out.print(arr[i][j]+" ");
////            }
////            System.out.println();
////        }
////        System.out.println();
////    }
////    public static void main(String[] args)
////    {
////        int[][] arr = {{1, 2, 3, 4, 5}, {6, 7, 8, 9, 10}, {11, 12, 13, 14, 15}};
////        int m = arr.length, n = arr[0].length;
////        print(arr);
////        //Spiral Print Logic
////        int minr = 0, maxr = m - 1;
////        int minc = 0, maxc = n - 1;
////
////        while (minr <= maxr && minc <= maxc)
////        {
////            //Left to Right
////            for (int j = minc; j <= maxc; j++) {
////                System.out.print(arr[minr][j] + " ");
////            }
////            minr++;
////            //Top to Bottom
////            if (minr > maxr || minc > maxc) {
////                break;
////            }
////            for (int i = minr; i <= maxr; i++) {
////                System.out.print(arr[i][maxc] + " ");
////            }
////            maxc--;
////            //right to left
////            if (minr > maxr || minc > maxc) {
////                break;
////            }
////            for (int j = maxc; j >= minc; j++) {
////                System.out.print(arr[maxr][j] + " ");
////            }
////            maxr--;
////            //Top to Bottom
////            if (minr > maxr || minc > maxc) {
////                break;
////            }
////            for (int i = maxr; i >= minr; i--) {
////                System.out.print(arr[i][minc]);
////            }
////            minc++;
////        }
////    }
////}
////
////package TwoDimensionalArray;
////
////public class spiralPrint {
////    // Function for printing the array
////    public static void print(int[][] arr) {
////        int m = arr.length, n = arr[0].length;
////        for (int i = 0; i < m; i++) {
////            for (int j = 0; j < n; j++) {
////                System.out.print(arr[i][j] + " ");
////            }
////            System.out.println();
////        }
////        System.out.println();
////    }
//
//
////By ChatGPT - Above code is corrected
//package TwoDimensionalArray;
//    public static void main(String[] args) {
//        int[][] arr = { { 1, 2, 3, 4, 5 }, { 6, 7, 8, 9, 10 }, { 11, 12, 13, 14, 15 } };
//        int m = arr.length, n = arr[0].length;
//        print(arr);
//
//        // Spiral Print Logic
//        int minr = 0, maxr = m - 1;
//        int minc = 0, maxc = n - 1;
//
//        while (minr <= maxr && minc <= maxc) {
//            // Left to Right
//            for (int j = minc; j <= maxc; j++) {
//                System.out.print(arr[minr][j] + " ");
//            }
//            minr++;
//
//            // Top to Bottom
//            if (minr > maxr || minc > maxc) {
//                break;
//            }
//            for (int i = minr; i <= maxr; i++) {
//                System.out.print(arr[i][maxc] + " ");
//            }
//            maxc--;
//
//            // Right to Left
//            if (minr > maxr || minc > maxc) {
//                break;
//            }
//            for (int j = maxc; j >= minc; j--) {
//                System.out.print(arr[maxr][j] + " ");
//            }
//            maxr--;
//
//            // Bottom to Top
//            if (minr > maxr || minc > maxc) {
//                break;
//            }
//            for (int i = maxr; i >= minr; i--) {
//                System.out.print(arr[i][minc] + " ");
//            }
//            minc++;
//        }
//    }
//}
