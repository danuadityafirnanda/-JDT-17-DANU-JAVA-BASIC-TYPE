package com.indivaragroup.report.type.data.array;

public class TypeDataArray {
    public void arrayAccess(){
        int[][] data = {
                {1,2,3},
                {4,5,6}
        };

        int nilai = data[1][2];
        System.out.println("nilai data index[1][2] adalah " + nilai);

        int[][] matrix = new int[2][3];
        matrix[0][0] = 10;
        matrix[0][1] = 20;
        System.out.println();
    }
}
