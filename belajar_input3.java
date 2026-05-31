//Nama : Priscillia Angelica Natasya Sihite
//Nim :09020282428055

import javax.swing.JOptionPane;

public class belajar_input3
{
    public static void main(String[] args)
    {
        String nama = "";
        nama = JOptionPane.showInputDialog("Masukkan nama");
        String msg = "Selamat Belajar " +nama;
        JOptionPane.showMessageDialog(null,msg);
    }
}   