public class MainOverload {
    public static void main(String[] args) {
        StudentRecord2 student = new StudentRecord2();

        student.setName("Anna");
        student.setAddress("Philippines");
        student.setAge(15);
        student.setMathGrade(80.0);
        student.setEnglishGrade(95.5);
        student.setScienceGrade(100.0);

        student.print("data identitas");
        student.print(student.getMathGrade(), student.getEnglishGrade(), student.getScienceGrade());

        System.out.println("Rata-rata Nilai = " + student.getAverage());
    }
}
