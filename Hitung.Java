// Nama : Priscillia Angelica Natasya Sihite
// Nim : 09020282428055
// Membuat Constructor


class konstruktor {
    int panjang;
    int lebar;

    // Constructor
    konstruktor() 
    {
        panjang = 15;
        lebar = 4;
    }

    int luas() 
    {
        return (panjang * lebar);
    }
}

public class Hitung 
{
    public static void main(String[] args) 
    {
        konstruktor k1, k2;
        k1 = new konstruktor();
        k2 = new konstruktor();

        System.out.println("Luas Persegi Panjang ke-1: " + k1.luas());
        System.out.println("Luas Persegi Panjang ke-2: " + k2.luas());
    }
}


// NOTE :
// ❖ Penjelasan syntax:
// class konstruktor → class dengan atribut panjang & lebar.
// konstruktor() → constructor otomatis dipanggil saat object dibuat.
// int luas() → method untuk menghitung luas.
// new konstruktor(); → membuat object dengan nilai default dari constructor.