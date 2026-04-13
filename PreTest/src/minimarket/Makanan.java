package minimarket;

public class Makanan extends Produk {

    String rasa;

    // Konstruktor subclass
    public Makanan(String namaProduk, double harga, String rasa) {
        super(namaProduk, harga);
        this.rasa = rasa;
    }

    // Override method
    @Override
    public void tampilkanDetail() {
        super.tampilkanDetail();
        System.out.println("Rasa: " + rasa);
    }
}