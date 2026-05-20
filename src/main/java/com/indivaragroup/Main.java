package com.indivaragroup;

import com.indivaragroup.activity.todo.ToDo;
import com.indivaragroup.activity.todo.model.*;
import com.indivaragroup.house.floor.logic.CeramicCheck;
import com.indivaragroup.movie.jav.dto.JavPlaylistDTO;
import com.indivaragroup.movie.jav.logic.JavPlaylist;
import com.indivaragroup.registration.identify.CalculationRegistrationIdentify;
import com.indivaragroup.type.data.array.TypeDataArray;
import com.indivaragroup.students.grading.StudentsGradingPredicate;
import com.indivaragroup.type.data.conversion.DataTypeConversion;
import com.indivaragroup.type.data.primitive.CharacterDataType;
import com.indivaragroup.type.data.primitive.TypeDataNonPrimitive;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void arrayAccess(){
        TypeDataArray arr = new TypeDataArray();
        arr.arrayAccess();
    }

    static void helloWord(){
        String helloword = "Hello Word";
        System.out.println("Ini String = " + helloword);

        int helloInt = 23;
        System.out.println("Ini Integer = " + helloInt);

        double helloDouble = 3.14;
        System.out.println("Ini Double = " + helloDouble);

        boolean helloBollean = true;
        System.out.println("Ini Boolean = " + helloBollean);

        char helloChar = 'A';
        System.out.println("Ini Chart = " + helloChar);
    }

    static void ceramicCheck(){
        CeramicCheck ck = new CeramicCheck();
        ck.checkType();
    }

    static void ktpCheck(){
        CalculationRegistrationIdentify cal = new CalculationRegistrationIdentify();
        cal.ktpCalculation(10000f);
    }

    static void studentsGrade(){
        String[] listName = {
                "Andi", "Budi", "Citra", "Dewi", "Eka",
                "Fajar", "Gita", "Hadi", "Intan", "Joko",
                "Kirana", "Lukman", "Maya", "Naufal", "Oktavia",
                "Putra", "Qori"
        };
        int[] listGrade = {
                100, 99, 90, 89, 80,
                79, 70, 69, 50, 76,
                91, 84, 87, 79, 93,
                81, 86
        };

        StudentsGradingPredicate aClassStudents = new StudentsGradingPredicate();
        aClassStudents.printPredicateFull(listName, listGrade);
    }

    static void movieUpdate(){
        List<JavPlaylistDTO> rawData = new ArrayList<>();

        rawData.add(new JavPlaylistDTO("STAR-4124", "2025-05-04"));
        rawData.add(new JavPlaylistDTO("STAR-4250", "2025-10-12"));
        rawData.add(new JavPlaylistDTO("STAR-4500", "2026-02-15"));
        rawData.add(new JavPlaylistDTO("STAR-4600", "2026-08-20"));

        JavPlaylist pl = new JavPlaylist();

        pl.processData(rawData);

        System.out.println("=== List Udah Ngga Update (< 2026) ===");
        List<JavPlaylistDTO> oldList = pl.getListUdahNggaUpdate();
        for (JavPlaylistDTO dto : oldList) {
            System.out.println("Code: " + dto.getReleaseCode() + " | Date: " + dto.getReleaseDate());
        }

        System.out.println("\n=== List Masih Update (>= 2026) ===");
        List<JavPlaylistDTO> newList = pl.getListMasihUpdate();
        for (JavPlaylistDTO dto : newList) {
            System.out.println("Code: " + dto.getReleaseCode() + " | Date: " + dto.getReleaseDate());
        }
    }


    public static void main(String[] args){
        System.out.println("============HELLO WORLD============");
        helloWord();

//        1. house floor / keramik
        System.out.println("============CERAMIC============");
        ceramicCheck();

//        2. registration personal id
        System.out.println("============IDENTIFY REG============");
        ktpCheck();

//        3. scoring students
        System.out.println("============STUDENTS============");
        studentsGrade();

//        4. narrowing / casting data number
        System.out.println("============CASTING============");
        DataTypeConversion.casting();

//        5. primitive data
        System.out.println("============PRIMITIVE DATA============");
        TypeDataNonPrimitive.getTypeDataNonPrimitive();
        CharacterDataType.demo();

//        6. type data array
        System.out.println("============ARRAY ACCESS============");
        arrayAccess();

//        7. favorite list movie
        System.out.println("============MOVIE============");
        movieUpdate();

//        8. To do
        System.out.println("============TODO============");
        ToDo todolist = new ToDo();
        todolist.start();

    }

}
