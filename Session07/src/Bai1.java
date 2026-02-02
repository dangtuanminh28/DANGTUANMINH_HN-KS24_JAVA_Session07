class Student {
    private String studentID;
    private String studentName;

    public static int totalStudent = 0;

    public Student(String studentID, String studentName) {
        this.studentID = studentID;
        this.studentName = studentName;
        totalStudent++;
    }

    public void displayInfo() {
        System.out.println("Mã sinh viên: " + studentID + " | Tên: " + studentName);
    }

    public static void displayTotal() {
        System.out.println("Kết quả: " + totalStudent);
    }
}

public class Bai1 {
    public static void main(String[] args) {
        Student s1 = new Student("SV01", "Dang Tuan Minh");
        Student s2 = new Student("SV02", "Nguyen Van Anh");
        Student s3 = new Student("SV03", "Le Thi Trang");

        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();

        Student.displayTotal();
    }
}