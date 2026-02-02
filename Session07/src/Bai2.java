class Customer {
    private String id;
    private String name;

    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

public class Bai2 {
    public static void main(String[] args) {
        int a = 10;
        int b = a; // Sao chép dữ liệu từ a sang b
        b = 20;    // Thay đổi b không ảnh hưởng đến a
        System.out.println("a: " + a); // 10
        System.out.println("b: " + b); // 20

        Customer c1 = new Customer("SV01", "Tuan Minh");
        Customer c2 = c1; // Sao chép dữ liệu từ s1 sang s2 (cùng trỏ vào 1 vùng nhớ)

        c2.setName("Gia Bao"); // Thay đổi tên qua s2

        System.out.println("Tên khách đầu: " + c1.getName()); // Bị đổi thành Gia Bao
        System.out.println("Tên khác hai: " + c2.getName()); // Cũng là Gia Bao
    }
}
