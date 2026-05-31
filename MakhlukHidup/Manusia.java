public class Manusia extends MakhlukHidup 
{
    private String duaKaki;
    private String bernafas;

    public Manusia(String duaKaki) 
    {
        this.duaKaki = duaKaki;
    }

    @Override
    public void berdiri() 
    {
        System.out.println("Manusia berdiri menggunakan " + duaKaki);
    }
}
