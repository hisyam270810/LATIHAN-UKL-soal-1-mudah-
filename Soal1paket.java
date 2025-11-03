package LatihanUjianKenaikanLevel;

import java.util.Scanner;

public class Soal1paket {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
            //input data pengguna
            System.out.print("Masukkan berat paket (kg): ");
            double berat=input.nextDouble();

            System.out.print("Masukkan jarak pengiriman (km): ");
            double jarak=input.nextDouble();

            System.out.print("Masukkan volume paket (cm3): ");
            double volume=input.nextDouble();

            double tarifPerKg=0;
            double BiayaVolume=0;
            double totalBiaya;

            //menentukan tarif per kg berdasarkan jarak
            if (jarak <= 10) {
                tarifPerKg = 5000;
            } else if (jarak <= 50) {
                tarifPerKg = 6000;
            } 
            //biaya tambahan jika melebihi batas volume
            if (volume > 100) {
                BiayaVolume = 50000;
            }
            //menghitung hasil biaya pengiriman
            totalBiaya = (tarifPerKg * berat) + BiayaVolume;

            System.out.println("===========RINCIAN BIAYA PENGUIRIMAN===========");
            System.out.println("Berat paket: " + berat + " kg");
            System.out.println("jarak pengiriman:"+jarak+"km");
            System.out.println("volume paket:"+volume+"cm3");
            System.out.println("tarif per kg:Rp"+tarifPerKg);
            System.out.println("biaya volume"+BiayaVolume);
            System.out.println("===================================================");
            System.out.println("total biaya      :Rp"+totalBiaya);

            input.close();
        }
    }


