import java.util.Scanner;

/**
 * Q03_CompareGreater
 * 入力値が100より大きいかどうかを表示します。
 */
public class Q03_CompareGreater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("数値を入力: ");
        int n = sc.nextInt();
        System.out.println("100より大きい？: " + (n > 100));
        sc.close();
    }
}
