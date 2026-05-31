// Nama : Priscillia Angelica Natasya Sihite
// Nim : 09020282428055
// Program OOP


class TabungOOP {
    double jariJari;
    double tinggi;

    double hitungVolume() {
        return Math.PI * jariJari * jariJari * tinggi;
    }
}

public class VolumeTabungOOP {
    public static void main(String[] args) {
        TabungOOP t = new TabungOOP();
        t.jariJari = 7;
        t.tinggi = 10;

        System.out.println("Volume Tabung (OOP) = " + t.hitungVolume());
    }
}


// Analisis Syntax:
// class TabungOOP → merepresentasikan objek tabung.
// double hitungVolume() → method khusus untuk menghitung volume tabung.
// Di VolumeTabungOOP, dibuat object t, lalu method dipanggil.
// Data (jariJari, tinggi) dan logika (hitungVolume()) disatukan dalam objek → sesuai prinsip OOP.