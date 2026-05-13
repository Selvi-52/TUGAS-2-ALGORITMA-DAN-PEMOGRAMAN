package com.Gajikaryawan;
import java.util.Scanner;
public class Main {
   public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner input = new Scanner(System.in);

        String golongan;
        int jamLembur;
        double gajiPokok = 0;
        double persenLembur = 0;
        double gajiLembur;
        double totalGaji;

      
        System.out.print("Masukkan Golongan Karyawan (A/B/C): ");
        golongan = input.nextLine();

        System.out.print("Masukkan Jam Lembur: ");
        jamLembur = input.nextInt();

       
        if (golongan.equalsIgnoreCase("A")) {
            gajiPokok = 5000000;
        } else if (golongan.equalsIgnoreCase("B")) {
            gajiPokok = 6500000;
        } else if (golongan.equalsIgnoreCase("C")) {
            gajiPokok = 9500000;
        } else {
            System.out.println("Golongan tidak valid!");
            return;
        }

      
        if (jamLembur == 1) {
            persenLembur = 0.30;
        } else if (jamLembur == 2) {
            persenLembur = 0.32;
        } else if (jamLembur == 3) {
            persenLembur = 0.34;
        } else if (jamLembur == 4) {
            persenLembur = 0.36;
        } else if (jamLembur >= 5) {
            persenLembur = 0.38;
        } else {
            persenLembur = 0;
        }

        gajiLembur = gajiPokok * persenLembur;
        totalGaji = gajiPokok + gajiLembur;

     
        System.out.println("\n===== HASIL PERHITUNGAN =====");
        System.out.println("Golongan Karyawan : " + golongan);
        System.out.println("Gaji Pokok        : Rp " + gajiPokok);
        System.out.println("Gaji Lembur       : Rp " + gajiLembur);
        System.out.println("Total Penghasilan : Rp " + totalGaji);
    }
}
