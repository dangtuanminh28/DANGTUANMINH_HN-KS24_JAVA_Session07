class ScoreUtils {
    public static boolean checkPass(double score) {
        return score >= 5.0;
    }

    public static double calculateAverage(double[] scores) {
        if (scores == null || scores.length == 0) {
            System.err.println("Kết quả ko hợp lệ");
            return 0;
        }
        double sum = 0;
        for (double s : scores) {
            sum += s;
        }
        return sum / scores.length;
    }
}

public class Bai3 {
    public static void main(String[] args) {
        double[] scoreList = {6.5, 8.0, 4.5, 7.2, 4.9, 5.0, 0};

        System.out.print("Danh sách điểm: ");
        for (int i = 0; i < scoreList.length; i++) {
            System.out.print(scoreList[i] + (i < scoreList.length - 1 ? ", " : ""));
        }

        System.out.println("\n>> Kết quả xử lý:");

        double avg = ScoreUtils.calculateAverage(scoreList);
        System.out.printf("- Điểm trung bình cả lớp: %.2f\n", avg);

        for (double score : scoreList) {
            boolean isPass = ScoreUtils.checkPass(score);
            String ketQua = isPass ? "Đạt" : "Trượt";
            System.out.println("- Điểm " + score + ": " + ketQua);
        }
    }
}
