package Bai6;

public class Main {
    public static void main(String[] args) {
        User u1 = new User(1, "dev_a", "123456");
        User u2 = new User(2, "dev_b", "654321");
        User u3 = new User(3, "dev_c", "admin123");

        // Thêm mới
        UserManager.addUser(u1);
        UserManager.addUser(u2);
        UserManager.addUser(u3);

        System.out.println(">> Đã thêm 3 user vào hệ thống.");
        System.out.println("Danh sách hiện tại:");
        for (User u : UserManager.users) {
            System.out.println(u);
        }

        System.out.println("\n>> Kiểm tra đăng nhập:");
        testLogin("dev_a", "123456");
        testLogin("dev_b", "sai_pass");
        testLogin("dev_c", "pass");
    }

    public static void testLogin(String user, String pass) {
        boolean result = UserManager.checkLogin(user, pass);
        System.out.println("- Login (" + user + ", " + pass + "): " + (result ? "Thành công!" : "Thất bại!"));
    }
}
