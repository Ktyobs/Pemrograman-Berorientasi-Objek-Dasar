//PRISCILLIA ANGELICA NATASYA SIHITE
//09020282428055

public class MainMakhlukHidup {

    public void cekMakhlukHidup(MakhlukHidup mHidup) 
    {
        mHidup.berdiri();
    }

    public static void main(String[] args) {
        MainMakhlukHidup mh = new MainMakhlukHidup();
        mh.cekMakhlukHidup(new Manusia("Dua Kaki"));
    }
}
