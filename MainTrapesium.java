// Nama : Priscillia Angelica Natasya Sihite
// Nim : 09020282428055
// Luas trapesium


class Trapesium 
{
    double sisiAtas;
    double sisiBawah;
    double tinggi;

    void hitungLuas() 
    {
        double luas = 0.5 * (sisiAtas + sisiBawah) * tinggi;
        System.out.println("Luas Trapesium = " + luas);
    }
}

public class MainTrapesium 
{
    public static void main(String[] args) 
    {
        Trapesium t = new Trapesium();
        t.sisiAtas = 6;
        t.sisiBawah = 10;
        t.tinggi = 7;
        t.hitungLuas();
    }
}


// Analisis Syntax:
// class Trapesium → class untuk bentuk trapesium.
// sisiAtas, sisiBawah, tinggi → atribut.
// Rumus luas: (a + b) * t / 2.
// Di MainTrapesium, object dibuat dan diberi nilai, lalu dipanggil method hitungLuas().