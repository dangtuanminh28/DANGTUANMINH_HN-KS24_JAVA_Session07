class ClassRoom {
        public static double classFund = 0;
        private String studentName;

        public ClassRoom(String studentName) {
            this.studentName = studentName;
        }

        public void contribute(double amount) {
            classFund += amount;
            System.out.println(studentName + " đã đóng: " + amount + " VNĐ");
        }

        public static void showTotalFund() {
            System.out.println("Tổng quỹ lớp hiện tại: " + classFund + " VNĐ");
        }
    }
 public class Bai4 {
     public static void main(String[] args) {
         ClassRoom sv1 = new ClassRoom("Minh");
         sv1.contribute(5000);

         ClassRoom sv2 = new ClassRoom("Duy");
         sv2.contribute(12000);

         ClassRoom sv3 = new ClassRoom("Nam");
         sv3.contribute(2000);

         ClassRoom.showTotalFund();
     }
 }
