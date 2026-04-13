package perusahaan;

public class Karyawan {
    private String idKaryawan;
    private String nama;
    private int tahunMasuk;
    private double gajiPokok;
    private double ratingKinerja;

    public Karyawan(String id, String nama, int tahun, double gaji, double rating) {
        this.idKaryawan = id;
        this.nama = nama;
        this.tahunMasuk = tahun;
        this.gajiPokok = gaji;

        if (rating < 1.0 || rating > 5.0)
            this.ratingKinerja = 3.0;
        else
            this.ratingKinerja = rating;
    }

    public String getNama() {
        return nama;
    }
    public double getRatingKinerja() {
        return ratingKinerja;
    }
    public int getTahunMasuk() {
        return tahunMasuk;
    }
    public double getGajiPokok() {
        return gajiPokok;
    }

    public double hitungGajiTotal() {
        int tahunSekarang = 2026;
        int masaKerja = tahunSekarang - tahunMasuk;

        double bonus = gajiPokok * 0.05 * masaKerja;
        double total = gajiPokok + bonus;

        if (ratingKinerja < 2.5) {
            total *= 0.9;
        }

        return total;
    }

    public void displayInfo() {
        System.out.println("ID: " + idKaryawan);
        System.out.println("Nama: " + nama);
        System.out.println("Tahun Masuk: " + tahunMasuk);
        System.out.println("Rating: " + ratingKinerja);
        System.out.println("Gaji Pokok: " + gajiPokok);
    }
}