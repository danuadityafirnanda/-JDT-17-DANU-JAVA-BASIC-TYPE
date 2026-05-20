package com.indivaragroup.report.students.grading;

public class StudentsGradingPredicate {

    public void printPredicateFull(String[] name, int[] grade){

        for (int i = 0; i < name.length - 1; i++){
            System.out.printf("Nama siswa %s dengan nilai %d, memiliki predikat %s\n",
                    name[i],
                    grade[i],
                    calculatePredicate(grade[i]));
        }
    }

    private String calculatePredicate(int grade){
        String statusSiswa;

        if(grade == 100){
            statusSiswa = "JAGO BANGET";
        } else if(grade >= 90){
            statusSiswa = "JAGO";
        } else if (grade >= 70){
            statusSiswa = "BIASA AJA";
        } else {
            statusSiswa = "PERLU BELAJAR";
        }

        return statusSiswa;
    }
}
