import java.util.Scanner;

/**
 * Q02_CompareNotEqual
 * 入力した数値が10以外かを判定します。
 */
public class Q02_CompareNotEqual {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("数値を入力: ");
        int n = sc.nextInt();
        System.out.println("10ではない？: " + (n != 10));
        sc.close();
    }
}
