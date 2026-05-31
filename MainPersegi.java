// Nama : Priscillia Angelica Natasya Sihite
// Nim : 09020282428055
// Luas persegi panjang


class PersegiPanjang 
{
    double panjang;
    double lebar;

    void hitungLuas() 
    {
        double luas = panjang * lebar;
        System.out.println("Luas Persegi Panjang = " + luas);
    }
}

public class MainPersegi 
{
    public static void main(String[] args) 
    {
        PersegiPanjang p1 = new PersegiPanjang();
        p1.panjang = 8;
        p1.lebar = 5;
        p1.hitungLuas();
    }
}


// Analisis Syntax:
// class PersegiPanjang → class dengan atribut panjang & lebar.
// void hitungLuas() → menghitung luas dengan perkalian.
// Di MainPersegi, dibuat object p1, diberi nilai atribut, lalu method hitungLuas() dijalankan.