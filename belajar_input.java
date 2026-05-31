//Nama : Priscillia Angelica Natasya Sihite
//Nim :09020282428055

import java.util.Scanner;

public class belajar_input
{
    public static void main(String[] args)
    {
        String nama, jurusan, fakultas, universitas;
        
        Scanner input = new Scanner(System.in);
        System.out.print("Nama : ");
        nama = input.nextLine();
        
        System.out.print("Jurusan : ");
        jurusan = input.nextLine();
        
        System.out.print("Fakultas : ");
        fakultas = input.nextLine();
        
        System.out.print("Universitas : ");
        universitas = input.nextLine();
    }
}