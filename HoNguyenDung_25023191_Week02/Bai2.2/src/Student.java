//Student
public class Student {
    
    private String id;
    private String name;
    private String email;
    private double GPA;

    public Student() {
    }

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.email = "Not Update Yet";
        this.GPA = 0.0;
    }

    public Student(String id, String name, String email, double GPA) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.setGPA(GPA);
    }

    public void setGPA(double check) {
        if ( check < 0.0 || check > 4.0) {
            System.out.println("The GPA is invalid");
        } else {
            this.GPA = check;
        }
    }
    
    public void printStudent() {
        System.out.println("Student ID : " + id + " | Student name : " + name + " | Student email : " + email + " | Student GPA : " + GPA );
    }

    public static void main(String[] args) {

        System.out.println("---TESTING---");
        Student Nguyen_Van_A = new Student();
        System.out.println("Sinh vien duoc tao boi constructer mac dinh");
        Nguyen_Van_A.printStudent();

        System.out.println("Sinh vien duoc tao boi constructer 2 tham so");
        Student Nguyen_Van_B = new Student("25023111", "Nguyen Van B");
        Nguyen_Van_B.printStudent();

        System.out.println("Sinh vien duoc tao boi constructer du tham so, voi GPA > 4.0");
        Student Nguyen_Van_C = new Student("25023222", "Nguyen Van C", "25023222.@vnu.edu.vn", 5.0);
        Nguyen_Van_C.printStudent();
    }



}