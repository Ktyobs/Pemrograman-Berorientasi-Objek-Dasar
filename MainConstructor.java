//PRISCILLIA ANGELICA NATASYA SIHITE
//0909020282428055

class Mahasiswa {
    private String nama;
    private String nim;
    private String jurusan;
    private String fakultas;
    private double ipSemester;
    private double ipKumulatif;

    // Default constructor
    Mahasiswa() {
        this.nama = "Nama Default";
        this.nim = "000000";
        this.jurusan = "Belum ditentukan";
        this.fakultas = "Belum ditentukan";
        this.ipSemester = 0.0;
        this.ipKumulatif = 0.0;
    }

    // Constructor dengan parameter identitas
    Mahasiswa(String nama, String nim, String jurusan, String fakultas) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.fakultas = fakultas;
    }

    // Constructor dengan identitas + nilai
    Mahasiswa(String nama, String nim, String jurusan, String fakultas, double ipSemester, double ipKumulatif) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.fakultas = fakultas;
        this.ipSemester = ipSemester;
        this.ipKumulatif = ipKumulatif;
    }

    // Method untuk menampilkan data
    public void tampilkanData() {
        System.out.println("\n=== Identitas Mahasiswa ===");
        System.out.println("Nama        : " + nama);
        System.out.println("NIM         : " + nim);
        System.out.println("Jurusan     : " + jurusan);
        System.out.println("Fakultas    : " + fakultas);
        System.out.println("IP Semester : " + ipSemester);
        System.out.println("IP Kumulatif: " + ipKumulatif);
    }
}

public class MainConstructor {
    public static void main(String[] args) {
        // Menggunakan default constructor
        Mahasiswa m1 = new Mahasiswa();
        m1.tampilkanData();

        // Menggunakan constructor identitas
        Mahasiswa m2 = new Mahasiswa("Angel", "09020282428055", "Sistem Informasi", "Teknik");
        m2.tampilkanData();

        // Menggunakan constructor lengkap
        Mahasiswa m3 = new Mahasiswa("Lily", "09020282429019", "Informatika", "Teknik", 3.8, 3.7);
        m3.tampilkanData();
    }
}
