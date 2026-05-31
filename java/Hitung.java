// Class Konstruktor
class Konstruktor {
    int p; // panjang
    int l; // lebar
    
    // // Constructor default
    // Konstruktor() {
    //     p = 15;
    //     l = 4;
    // }

    // Method untuk menghitung luas
    int luas() {
        return (p * l);
    }
}

// Ubah nama class public jadi Main
public class Hitung {
    public static void main (String[] args) {
        Konstruktor k1, k2;
        k1 = new Konstruktor();
        k2 = new Konstruktor();
        
        System.out.println("Luas Persegi Panjang K1 : " + k1.luas());
        System.out.println("Luas Persegi Panjang K2 : " + k2.luas());
    }
}
