//PRISCILLIA ANGELICA NATASYA SIHITE
//0909020282428055

public class StudentData {
    private int stuID;
    private String stuName;
    private int stuAge;

    // Default Constructor
    StudentData() {
        stuID = 100;
        stuName = "New Student";
        stuAge = 18;
    }

    // Parameterized Constructor
    StudentData(int num1, String str, int num2) {
        stuID = num1;
        stuName = str;
        stuAge = num2;
    }

    // Getter dan Setter
    public int getStuID() {
        return stuID;
    }
    public void setStuID(int stuID) {
        this.stuID = stuID;
    }

    public String getStuName() {
        return stuName;
    }
    public void setStuName(String stuName) {
        this.stuName = stuName;
    }

    public int getStuAge() {
        return stuAge;
    }
    public void setStuAge(int stuAge) {
        this.stuAge = stuAge;
    }
}
