import java.util.Scanner;

/**
 * Q10_IsLeapYear
 * 入力した年がうるう年かどうかを判定します。
 */
public class Q10_IsLeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("西暦を入力: ");
        int year = sc.nextInt();
        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        System.out.println("うるう年ですか？: " + isLeap);
        sc.close();
    }
}
