// Nama : Priscillia Angelica Natasya Sihite
// Nim : 09020282428055
// Membuat Method


class kali {
    double a;
    double b;

    void hasil() {
        System.out.println("Hasil perkalian = " + (a*b));
    }
}

public class HasilPerkalian {
    public static void main(String[] args) 
    {
        kali variabel1, variabel2;

        variabel1 = new kali();
        variabel2 = new kali();

        variabel1.a = 3;
        variabel1.b = 6;

        variabel2.a = 5;
        variabel2.b = 10;

        variabel1.hasil();
        variabel2.hasil();
    }
}


// NOTE :
// ❖ Penjelasan syntax:
// class kali → punya atribut a dan b.
// void hasil() → method tanpa return, menampilkan perkalian.
// new kali(); → membuat object baru.
// variabel1.hasil(); → memanggil method dari object.