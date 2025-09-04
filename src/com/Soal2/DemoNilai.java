package com.Soal2;

public class DemoNilai {
     public static void main(String[] args ){
        Nilai nilai1 = new Nilai();

        nilai1.NIM = "2410631170158";
        nilai1.Nama = "Muhammad Maulana Evandra";
        nilai1.nilaiAbsen = 90;
        nilai1.nilaiTugas = 95;
        nilai1.nilaiUTS = 80;
        nilai1.nilaiUAS = 85;

        nilai1.Nilai();

        nilai1.CetakNilai();
    }
}
