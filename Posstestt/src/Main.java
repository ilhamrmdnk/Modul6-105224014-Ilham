import rental.*;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Kendaraan> daftar = new ArrayList<>();

        daftar.add(new Mobil("A0101AA", "Porche", 2020, 300000, 8));
        daftar.add(new Mobil("B0202BB", "Palisade", 2020, 250000, 5));
        daftar.add(new Motor("C0303CC", "Ninja", 2020, 150000, 250));
        daftar.add(new Motor("D0404DD", "Vario", 2022, 100000, 150));

        for (Kendaraan k : daftar) {

            k.displayInfo();
            System.out.println("Total Biaya Sewa selama 5 Hari: " + k.hitungHargaSewa(5));
            System.out.println("---------------------------");

        }
    }
}