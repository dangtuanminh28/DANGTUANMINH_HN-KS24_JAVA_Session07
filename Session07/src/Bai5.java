import java.util.Scanner;

class Config {
    public static final int MAX_SCORE = 10;
    public static final int MIN_SCORE = 0;;
}

public class Bai5 {
    public static void main(String[] args) {
        int studentScore = 11;
        // int studentScore = 10;
        // int studentScore = -1;

        System.out.println("Điểm số: ");
        if (studentScore > Config.MAX_SCORE) {
            System.err.println("Điểm không đc lớn hơn " + Config.MAX_SCORE);
        } else if (studentScore < Config.MIN_SCORE) {
            System.err.println("Điểm không đc nhỏ hơn " + Config.MIN_SCORE);
        }

    }
}
