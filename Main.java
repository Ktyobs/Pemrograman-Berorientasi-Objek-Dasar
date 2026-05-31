//PRISCILLIA ANGELICA NATASYA SIHITE
//0909020282428055

class Mahasiswa {
    private String nama;
    private String nim;
    private String jurusan;
    private String fakultas;

    // Setter untuk identitas
    public void setIdentitas(String nama, String nim, String jurusan, String fakultas) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.fakultas = fakultas;
    }

    // Overloading Method: menampilkan identitas
    public void tampilkan(String nama, String nim, String jurusan, String fakultas) {
        System.out.println("=== Identitas Mahasiswa ===");
        System.out.println("Nama     : " + nama);
        System.out.println("NIM      : " + nim);
        System.out.println("Jurusan  : " + jurusan);
        System.out.println("Fakultas : " + fakultas);
    }

    // Overloading Method: menampilkan prestasi akademik
    public void tampilkan(String nama, double ipSemester, double ipKumulatif, String beasiswa) {
        System.out.println("\n=== Prestasi Akademik ===");
        System.out.println("Nama          : " + nama);
        System.out.println("IP Semester   : " + ipSemester);
        System.out.println("IP Kumulatif  : " + ipKumulatif);
        System.out.println("Riwayat Beasiswa      : " + beasiswa);
    }
}

public class Main {
    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa();

        // Memanggil method tampilkan identitas
        mhs.tampilkan("Priscillia", "09020282428055", "Komputerisasi Akuntansi", "Ilmu Komputer");

        // Memanggil method tampilkan prestasi
        mhs.tampilkan("Priscillia", 4, 3.95, "Beasiswa Unggulan");
    }
}
