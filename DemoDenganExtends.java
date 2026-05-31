// NAMA : PRISCILLIA ANGELICA NATASYA SIHITE
// NIM   : 09020282428055

// Abstract class
abstract class BangunRuangExt {
    abstract double hitungVolume();
}

// Subclass Balok
class Balok extends BangunRuangExt {
    double p, l, t;

    public Balok(double p, double l, double t) {
        this.p = p;
        this.l = l;
        this.t = t;
    }

    @Override
    double hitungVolume() {
        return p * l * t;
    }
}

// Subclass Bola
class Bola extends BangunRuangExt {
    double r;

    public Bola(double r) {
        this.r = r;
    }

    @Override
    double hitungVolume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(r, 3);
    }
}

public class DemoDenganExtends {
    public static void main(String[] args) {
        Balok balok = new Balok(5, 3, 2);
        Bola bola = new Bola(7);

        System.out.println("Volume Balok (extends) = " + balok.hitungVolume());
        System.out.println("Volume Bola (extends)  = " + bola.hitungVolume());
    }
}
