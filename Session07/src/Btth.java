 class StudentBtth {
    private String id;
    private String name;
    public static int studentCount = 0;
    public static final String SCHOOL_NAME = "PTIT";

    public StudentBtth(String id, String name) {
        this.id = id;
        this.name = name;
        studentCount++;
    }


    public void displayInfo() {
        System.out.println("Mã SV: " + this.id);
        System.out.println("Tên SV: " + this.name);
        System.out.println("Trường: " + SCHOOL_NAME);
        System.out.println("-----------------------------");
    }

    public static void showTotalStudent() {
        System.out.println("\nTổng số sinh viên: " + studentCount);
    }
}

public class Btth {
     public static void main(String[] args) {

         // 2. Tạo đối tượng sinh viên thứ nhất
         StudentBtth s1 = new StudentBtth("SV001", "Đặng Tuấn Minh");
         s1.displayInfo();

         StudentBtth s2 = new StudentBtth("SV002", "Phạm Thị Anh");
         s2.displayInfo();

         StudentBtth s3 = new StudentBtth("SV003", "Trần Việt Nam");
         s3.displayInfo();

         StudentBtth.showTotalStudent();
         // StudentBtth.SCHOOL_NAME = "XYZ College"; lỗi
     }
 }