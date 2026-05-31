// Nama : Priscillia Angelica Natasya Sihite
// Nim : 09020282428055
// Membuat Object

class variabel {
    int lebar;
    int panjang;
}

public class NewClass2 {
    public static void main(String[] args) {
        double luas;
        variabel p = new variabel(); // membuat object
        p.panjang = 20;
        p.lebar = 10;
        luas = p.panjang * p.lebar;

        System.out.println("Luas Persegi : " + luas);
    }
}


// NOTE :
// ❖ Penjelasan syntax:
// class Variabel → berisi atribut lebar dan panjang.
// new Variabel(); → membuat object baru.
// p.lebar = 10; dan p.panjang = 20; → mengisi nilai atribut.
// luas = p.panjang * p.lebar; → menghitung luas.