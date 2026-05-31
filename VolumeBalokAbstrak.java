abstract class BangunRuang {
    // Abstract method untuk menghitung volume
    public abstract double hitungVolume();
}

class Balok extends BangunRuang {
    private double panjang;
    private double lebar;
    private double tinggi;

    public Balok(double panjang, double lebar, double tinggi) {
        this.panjang = panjang;
        this.lebar = lebar;
        this.tinggi = tinggi;
    }

    @Override
    public double hitungVolume() {
        return panjang * lebar * tinggi;
    }
}

public class VolumeBalokAbstrak {
    public static void main(String[] args) {
        Balok balok = new Balok(5, 3, 4);
        System.out.println("Volume balok adalah: " + balok.hitungVolume());
    }
}
