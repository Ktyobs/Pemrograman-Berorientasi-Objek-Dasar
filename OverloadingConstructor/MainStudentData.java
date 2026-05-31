//PRISCILLIA ANGELICA NATASYA SIHITE
//0909020282428055

public class MainStudentData {
    public static void main(String[] args) {
        // Default constructor
        StudentData data1 = new StudentData();
        System.out.println("Student Name is: " + data1.getStuName());
        System.out.println("Student Age is: " + data1.getStuAge());
        System.out.println("Student ID is: " + data1.getStuID());

        // Parameterized constructor
        StudentData data2 = new StudentData(555, "Chaitanya", 25);
        System.out.println("Student Name is: " + data2.getStuName());
        System.out.println("Student Age is: " + data2.getStuAge());
        System.out.println("Student ID is: " + data2.getStuID());
    }
}
