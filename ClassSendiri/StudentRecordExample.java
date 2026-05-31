//PRISCILLIA ANGELICA NATASYA SIHITE
//0909020282428055

class StudentRecord {
    private String name;
    private String address;
    private int age;
    private double mathGrade;
    private double englishGrade;
    private double scienceGrade;
    private double average;

    private static int studentCount;

    // Menghasilkan nama dari saya
    public String getName() 
    {
        return name;
    }

    // Mengubah nama siswa
    public void setName(String temp) 
    {
        name = temp;
    }

    // area penulisan kode lain 

    // menghitung rata" nilai mtk, bhs inggirs, ilmu pasti
    public double getAverage() {
        double result = 0;
        result= (mathGrade + englishGrade + scienceGrade) / 3;
        
        return result;
    }

    // Mwnghasilkan jumlah instance StudentRecord
    public static int getStudentCount() 
    {
        return studentCount;
    }
}

// Code StudentRecordExample :
public class StudentRecordExample 
{
    public static void main(String[] args) 
    {
        // membuat 3 object StudentRecord
        StudentRecord annaRecord = new StudentRecord();
        StudentRecord beahRecord = new StudentRecord();
        StudentRecord crisRecord = new StudentRecord();

        // memberi nama siswa
        annaRecord.setName("Anna");
        beahRecord.setName("Beah");
        crisRecord.setName("Cris");

        // menampilkan nama siswa "Anna"
        System.out.println(annaRecord.getName());

        // menampilkan jumlah siswa
        System.out.println("Count = " + StudentRecord.getStudentCount());
    }
}
