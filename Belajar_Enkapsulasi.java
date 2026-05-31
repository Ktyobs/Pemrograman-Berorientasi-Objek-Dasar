//PRISCILLIA ANGELICA NATASYA SIHITE
//09020282428055

// Class Belajar_Enkapsulasi
public class Belajar_Enkapsulasi 
{
    public static void main(String[] args) 
    {
        Encapsulation objek = new Encapsulation();
        objek.ModifiNama("Aulia Fitri");
        objek.ModifiAddress("Jalan Gatot Subroto No.15 Medan");
        objek.ModifiNim(191232009);

        System.out.println("Nama    : " + objek.getNama());
        System.out.println("Address : " + objek.getAddress());
        System.out.println("NIM     : " + objek.getNim());
    }
}

// Class Encapsulation
class Encapsulation {
    private String nama;
    private String address;
    private int nim;
    
    public String getNama() 
    {
        return this.nama;
    }
    
    public String getAddress() 
    {
        return this.address;
    }
    
    public int getNim() 
    {
        return this.nim;
    }
    
    public void ModifiNama(String nama) 
    {
        this.nama = nama;
    }
    
    public void ModifiAddress(String address) 
    {
        this.address = address;
    }
    
    public void ModifiNim(int nim) 
    {
        this.nim = nim;
    }
}
