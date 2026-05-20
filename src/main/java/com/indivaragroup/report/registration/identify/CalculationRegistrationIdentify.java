package com.indivaragroup.report.registration.identify;

//        1. Saya punya anak murid 17 orang
//        2. Dan saya harus memberikan nilai untuk  menilai kemampuan mereka
//        3. Hasil nilai tersebut harsu saya oleh berdasarkan nilai apabila
//          * Nilai 100 = Dia jago banget
//          * Nilai 90 = Dia belum jago banget tapi dia jago aja
//          * Nilai 70 = Dia B aja (Biasa Aja)
//          * Nilai dibawah 70 perlu belajar lagi
//        4. Kalau sudah keluar hasilnya di print namanya dan bisa diinput

public class CalculationRegistrationIdentify {

    public void ktpCalculation(double uang){
        boolean haveKtp = false;

        if(uang >= 10000f){
            System.out.printf("Saya punya uang Rp %d, Saya harus buat KTP\n", (int)uang);
            haveKtp = true;
            uang -= 5000f;
        }else {
            System.out.printf("Uang saya Rp %d, Saya tidak perlu bikin KTP\n", (int)uang);
        }

        System.out.println("Punya KTP = " + haveKtp);
        System.out.println("Sisa Uang = Rp." + (int)uang);
    }

}
