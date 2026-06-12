public class ArrayProblem4 {
    public static void main(String[] args) {
        int[][] mat1 = {{1, 2, 3}, {4, 5, 6}};
        int[][] mat2 = {{7, 8, 9}, {1, 2, 3}};
        int[][] oc = {{0, 0, 0}, {0, 0, 0}};
// matrix addition via using "for loop" for also oc
        for (int i = 0; i < mat1.length; i++) {
            for (int j = 0; j < mat1[i].length; j++) {
                oc[i][j] = mat1[i][j] + mat2[i][j];
            }
        }

        for (int a = 0; a < oc.length; a++) {
            for (int b = 0; b < oc[a].length; b++) {
                System.out.print(oc[a][b] + " ");
            }
            System.out.println();
        }
    }
}

// alternative version of using for loop w/0 create other loop for OC

//            for (int i =0;i < mat1.length; i++){
//            for (int j =0; j < mat1[i].length;j++){
//                oc [i][j] = mat1[i][j] + mat2[i][j];
//                System.out.print(oc[i][j]+ " ");
//            }
//            System.out.println();
//        }