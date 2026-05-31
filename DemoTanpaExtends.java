// NAMA : PRISCILLIA ANGELICA NATASYA SIHITE
// NIM   : 09020282428055

// Abstract class
abstract class BangunRuang {
    abstract double hitungVolume();
}

public class DemoTanpaExtends {
    public static void main(String[] args) {
        // Volume Balok tanpa extends
        BangunRuang balok = new BangunRuang() {
            double p = 5, l = 3, t = 2; // panjang, lebar, tinggi

            @Override
            double hitungVolume() {
                return p * l * t;
            }
        };

        // Volume Bola tanpa extends
        BangunRuang bola = new BangunRuang() {
            double r = 7; // jari-jari

            @Override
            double hitungVolume() {
                return (4.0 / 3.0) * Math.PI * Math.pow(r, 3);
            }
        };

        System.out.println("Volume Balok (tanpa extends) = " + balok.hitungVolume());
        System.out.println("Volume Bola (tanpa extends)  = " + bola.hitungVolume());
    }
}
