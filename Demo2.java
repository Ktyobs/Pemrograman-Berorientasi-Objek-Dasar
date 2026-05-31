// NAMA : PRISCILLIA ANGELICA NATASYA SIHITE
// NIM   : 09020282428055

// Abstract class
abstract class Kendaraan {
    String merk;
    int tahun;

    // method abstract
    abstract void jalan();

    // method non-abstract
    void info() {
        System.out.println("Merk: " + merk + ", Tahun: " + tahun);
    }
}

// Subclass Mobil mewarisi dari Kendaraan
class Mobil extends Kendaraan {

    @Override
    void jalan() {
        System.out.println("Mobil berjalan di jalan raya");
    }
}

public class Demo2 {
    public static void main(String[] args) {
        Mobil mobil = new Mobil();

        mobil.merk = "Lamborghini";
        mobil.tahun = 2019;

        mobil.info();
        mobil.jalan();
    }
}
