//PRISCILLIA ANGELICA NATASYA SIHITE
//09020282428055

abstract class P {
    abstract public void method2();
    int x,y,z;
    
    public void method1() {
        System.out.println("Method nyata dari class P");
        System.out.println("Nilai x,y didapatkan dalam class P");
        x = 12;
        y = 10;
    }
}

class Q extends P {
    public void method2() 
    {
        System.out.println("Method abstract yang sudah menjadi nyata dalam class P");
        z = x + y;

        System.out.println("Hasil perhtingan = "+z);
        System.out.println(" ");
    }
}

class Abstraksi_sederhana {
    public static void main(String [] args) 
    {
        Q objek = new Q();
        objek.method1();
        objek.method2();
    }
}

