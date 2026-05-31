// NAMA : PRISCILLIA ANGELICA NATASYA SIHITE
// NIM   : 09020282428055

// Class Biodata dengan enkapsulasi
class Biodata {
    // Atribut private - tidak bisa diakses langsung
    private String nama;
    private String nim;
    private String jurusan;
    private String fakultas;
    private String universitas;
    private String alamat;
    private String email;
    private String pekerjaan;
    private String hobi;
    private String keahlian;
    private String karya;
    
    // Constructor
    public Biodata(String nama, String nim, String jurusan, String fakultas, 
                   String universitas, String alamat, String email, 
                   String pekerjaan, String hobi, String keahlian, String karya) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.fakultas = fakultas;
        this.universitas = universitas;
        this.alamat = alamat;
        this.email = email;
        this.pekerjaan = pekerjaan;
        this.hobi = hobi;
        this.keahlian = keahlian;
        this.karya = karya;
    }
    
    // Getter methods
    public String getNama() { return nama; }
    public String getNim() { return nim; }
    public String getJurusan() { return jurusan; }
    public String getFakultas() { return fakultas; }
    public String getUniversitas() { return universitas; }
    public String getAlamat() { return alamat; }
    public String getEmail() { return email; }
    public String getPekerjaan() { return pekerjaan; }
    public String getHobi() { return hobi; }
    public String getKeahlian() { return keahlian; }
    public String getKarya() { return karya; }
    
    // Setter methods dengan validasi
    public void setNama(String nama) {
        if (nama != null && !nama.trim().isEmpty()) {
            this.nama = nama;
        }
    }
    
    public void setNim(String nim) {
        if (nim != null && !nim.trim().isEmpty()) {
            this.nim = nim;
        }
    }
    
    public void setJurusan(String jurusan) {
        if (jurusan != null && !jurusan.trim().isEmpty()) {
            this.jurusan = jurusan;
        }
    }
    
    public void setFakultas(String fakultas) {
        if (fakultas != null && !fakultas.trim().isEmpty()) {
            this.fakultas = fakultas;
        }
    }
    
    public void setUniversitas(String universitas) {
        if (universitas != null && !universitas.trim().isEmpty()) {
            this.universitas = universitas;
        }
    }
    
    public void setAlamat(String alamat) {
        if (alamat != null && !alamat.trim().isEmpty()) {
            this.alamat = alamat;
        }
    }
    
    public void setEmail(String email) {
        if (email != null && email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("Format email tidak valid!");
        }
    }
    
    public void setPekerjaan(String pekerjaan) {
        if (pekerjaan != null && !pekerjaan.trim().isEmpty()) {
            this.pekerjaan = pekerjaan;
        }
    }
    
    public void setHobi(String hobi) {
        if (hobi != null && !hobi.trim().isEmpty()) {
            this.hobi = hobi;
        }
    }
    
    public void setKeahlian(String keahlian) {
        if (keahlian != null && !keahlian.trim().isEmpty()) {
            this.keahlian = keahlian;
        }
    }
    
    public void setKarya(String karya) {
        if (karya != null && !karya.trim().isEmpty()) {
            this.karya = karya;
        }
    }
    
    // Method untuk menampilkan biodata lengkap
    public void tampilkanBiodata() {
        System.out.println("=== BIODATA LENGKAP ===");
        System.out.println("Nama        : " + nama);
        System.out.println("NIM         : " + nim);
        System.out.println("Jurusan     : " + jurusan);
        System.out.println("Fakultas    : " + fakultas);
        System.out.println("Universitas : " + universitas);
        System.out.println("Alamat      : " + alamat);
        System.out.println("Email       : " + email);
        System.out.println("Pekerjaan   : " + pekerjaan);
        System.out.println("Hobi        : " + hobi);
        System.out.println("Keahlian    : " + keahlian);
        System.out.println("Karya       : " + karya);
        System.out.println("========================");
    }
}

// Class utama
public class BiodataProgram {
    public static void main(String[] args) {
        // Membuat objek biodata dengan data Priscillia
        Biodata mahasiswa = new Biodata(
            "Priscillia Angelica Natasya Sihite",
            "09020282428055",
            "Sistem Informasi",
            "Ilmu Komputer dan Teknologi Informasi",
            "Universitas Sriwijaya",
            "Palembang, Sumatera Selatan",
            "priscillia@student.unsri.ac.id",
            "Mahasiswa",
            "Membaca, Coding, Mendengarkan Musik",
            "Java Programming, Database, Web Design",
            "Aplikasi Sistem Informasi Akademik"
        );
        
        // Menampilkan biodata
        mahasiswa.tampilkanBiodata();
        
        // Contoh penggunaan setter untuk mengubah data
        System.out.println("\n=== MENGUBAH DATA MENGGUNAKAN SETTER ===");
        mahasiswa.setHobi("Membaca, Coding, Mendengarkan Musik, Traveling");
        mahasiswa.setKeahlian("Java Programming, Database, Web Design, Mobile Development");
        
        System.out.println("Data setelah diupdate:");
        System.out.println("Hobi baru: " + mahasiswa.getHobi());
        System.out.println("Keahlian baru: " + mahasiswa.getKeahlian());
        
        // Contoh validasi email
        System.out.println("\n=== CONTOH VALIDASI EMAIL ===");
        mahasiswa.setEmail("email-tidak-valid"); // Akan menampilkan pesan error
        mahasiswa.setEmail("priscillia.new@gmail.com"); // Email valid
        System.out.println("Email terbaru: " + mahasiswa.getEmail());
    }
}