//NAMA : PRISCILLIA ANGELICA NATASYA SIHITE
//NIM : 09020282428055

// Abstract class
abstract class Kendaraan {
    String merk;
    int tahun;

    abstract void jalan();

    void info() {
        System.out.println("Merk: " + merk + ", Tahun: " + tahun);
    }
}

public class Demo {
    public static void main(String[] args) {
        Kendaraan mobil = new Kendaraan() {
            @Override
            void jalan() {
                System.out.println("Mobil berjalan");
            }
        };

        mobil.merk = "lamborghini";
        mobil.tahun = 2019;
        mobil.info();
        mobil.jalan();
    }
}
