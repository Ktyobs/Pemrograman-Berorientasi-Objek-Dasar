// Class Mobil
class Mobil {
    int kecepatan = 0; // atribut

    void gas() {
        kecepatan += 10;
        System.out.println("Mobil melaju, kecepatan: " + kecepatan + " km/jam");
    }

    void rem() {
        kecepatan -= 10;
        if (kecepatan < 0) {
            kecepatan = 0;
        }
        System.out.println("Mobil direm, kecepatan: " + kecepatan + " km/jam");
    }
}

// Main Program
public class MobilApp {
    public static void main(String[] args) {
        Mobil m1 = new Mobil(); // buat objek mobil

        m1.gas(); // tambah kecepatan
        m1.gas();
        m1.rem(); // kurangi kecepatan
    }
}
