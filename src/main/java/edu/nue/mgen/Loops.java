package edu.nue.mgen;

public class Loops {
        int[][] A = {{2,3,4},{3,4,5}};
    int[][] B = {{1,2},{3,4},{5,6}};
    
    public static void main(String[] args) {
        Loops loops = new Loops();
        
        int rowsA = loops.A.length;        
        int colsA = loops.A[0].length;     
        int rowsB = loops.B.length;        
        int colsB = loops.B[0].length;     
        
        if (colsA != rowsB) {
            System.out.println("Matrices cannot be multiplied!");
            System.out.println("Columns of A (" + colsA + ") ≠ Rows of B (" + rowsB + ")");
            return;
        }
        
        System.out.println("Matrices can be multiplied!");
        System.out.println("Result will be " + rowsA + "×" + colsB + " matrix\n");
        
        int[][] result = new int[rowsA][colsB];
        
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    result[i][j] += loops.A[i][k] * loops.B[k][j];
                }
            }
        }
        
        System.out.println("Result of A × B:");
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                System.out.print(result[i][j] + " ");
            }
        }
    }


}
