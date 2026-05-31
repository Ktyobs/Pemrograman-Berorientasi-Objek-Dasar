// Nama : Priscillia Angelica Natasya Sihite
// Nim : 09020282428055
// Luas isi tabung


class Tabung {
    double jariJari;
    double tinggi;

    void hitungLuas() 
    {
        double luas = 2 * Math.PI * jariJari * (jariJari + tinggi);
        System.out.println("Luas Permukaan Tabung = " + luas);
    }
}

public class MainTabung 
{
    public static void main(String[] args) 
    {
        Tabung t1 = new Tabung();
        t1.jariJari = 7;
        t1.tinggi = 10;
        t1.hitungLuas();
    }
}


// Analisis Syntax:
// class Tabung → mendefinisikan blueprint objek tabung.
// double jariJari; double tinggi; → atribut tabung.
// void hitungLuas() → method untuk menghitung luas permukaan tabung.
// Math.PI → konstanta bawaan Java untuk nilai π.
// Di MainTabung, object t1 dibuat (new Tabung()), nilai atribut diisi, lalu method dipanggil.