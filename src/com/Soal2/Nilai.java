package com.Soal2;

public class Nilai {
     String NIM;
    String Nama;
    double nilaiAbsen, nilaiTugas, nilaiUTS, nilaiUAS, nilaiAkhir;

    public void Nilai(){
        nilaiAkhir = (nilaiAbsen*0.1) + (nilaiTugas*0.2) + (nilaiUTS*0.3) + (nilaiUTS*0.4);
    }

    public void CetakNilai(){
        System.out.println("NIM             :" + NIM);
        System.out.println("Nama            :" + Nama);
        System.out.println("Nilai Absen     :" + nilaiAbsen);
        System.out.println("Nilai Tugas     :" + nilaiTugas);
        System.out.println("Nilai UTS       :" + nilaiUTS);
        System.out.println("Nilai UAS       :" + nilaiUAS);
        System.out.println("Nilai Akhir     :" + nilaiAkhir);

    }
}
