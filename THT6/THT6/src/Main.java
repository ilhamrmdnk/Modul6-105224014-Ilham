import perusahaan.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Karyawan> data = new ArrayList<>();

        // 5 objek sesuai soal
        data.add(new Karyawan("K01", "Budi", 2020, 5000000, 2.0));
        data.add(new Developer("D01", "Andi", 2018, 7000000, 4.0, "Senior", 20));
        data.add(new Developer("D02", "Siti", 2024, 6000000, 2.8, "Mid", 15));
        data.add(new Manajer("M01", "Rina", 2015, 10000000, 4.8, "IT", 10));
        data.add(new Manajer("M02", "Doni", 2025, 9000000, 3.5, "HR", 3));

        double totalGaji = 0;
        double totalRating = 0;

        double gajiTertinggi = 0;
        String namaTertinggi = "";

        System.out.println("===== DATA KARYAWAN =====");

        for (Karyawan k : data) {
            k.displayInfo();

            double gaji = k.hitungGajiTotal();
            System.out.println("Total Gaji: Rp " + gaji);
            System.out.println("----------------------");

            totalGaji += gaji;
            totalRating += k.getRatingKinerja();

            if (gaji > gajiTertinggi) {
                gajiTertinggi = gaji;
                namaTertinggi = k.getNama();
            }
        }

        System.out.println("\n===== HASIL =====");
        System.out.println("Total Anggaran Gaji: Rp " + totalGaji);
        System.out.println("Highest Earner: " + namaTertinggi);
        System.out.println("Rata-rata Rating: " + (totalRating / data.size()));
    }
}