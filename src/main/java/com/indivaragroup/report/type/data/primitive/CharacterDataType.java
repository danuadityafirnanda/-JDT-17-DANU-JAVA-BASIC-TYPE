package com.indivaragroup.report.type.data.primitive;

public class CharacterDataType {
    public static void demo(){
        char huruf = 'A';
        char angka = '7';
        char simbol = '#';
        char spasi = ' ';

        System.out.println("Huruf : " + huruf);
        System.out.println("Angka : " + angka);
        System.out.println("Simbol: " + simbol);
        System.out.println("Spasi : [" + spasi + "]");

        char newline = '\n';
        char tab = '\t';
        char qoute = '\'';

        System.out.println("Escape Sequence:");
        System.out.println("Baris 1" + newline + "Baris 2");
        System.out.println("Kolom1" + tab + "Kolom2");
        System.out.println("Tanda kutip: " + qoute);
    }
}
