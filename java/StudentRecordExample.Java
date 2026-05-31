// Class StudentRecord
public class StudentRecord
{
    private String name;
    private String address;
    private int age;
    private double mathGrade;
    private double englishGrade;
    private double scienceGrade;
    private double average;

    private static int studentCount;

    // Constructor
    public StudentRecord() {
        studentCount++;
    }

    /**
     * Menghasilkan nama dari Siswa
     */
    public String getName()
    {
        return name;
    }

    /**
     * Mengubah nama siswa
     */
    public void setName(String temp)
    {
        name = temp;
    }

    // area penulisan kode lain

    /**
     * Menghitung rata-rata nilai Matematika, Bahasa Inggris, 
     * Ilmu Pengetahuan
     */
    public double getAverage()
    {
        double result = 0;
        result = (mathGrade + englishGrade + scienceGrade) / 3;
        return result;
    }

    /**
     * Menghasilkan jumlah instance StudentRecord
     */
    public static int getStudentCount()
    {
        return studentCount;
    }
}

// Class untuk menjalankan program
public class StudentRecordExample
{
    public static void main(String[] args)
    {
        // membuat 3 object StudentRecord
        StudentRecord annaRecord = new StudentRecord();
        StudentRecord beahRecord = new StudentRecord();
        StudentRecord crisRecord = new StudentRecord();

        // Memberi nama siswa
        annaRecord.setName("Anna");
        beahRecord.setName("Beah");
        crisRecord.setName("Cris");

        // Menampilkan nama siswa "Anna"
        System.out.println(annaRecord.getName());

        // Menampilkan jumlah siswa
        System.out.println("Count=" + StudentRecord.getStudentCount());
    }
}
