import java.util.Scanner;

/**
 * Q07_CompareRange
 * 入力値が1〜100の範囲内かを判定します。
 */
public class Q07_CompareRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("数値を入力: ");
        int n = sc.nextInt();
        System.out.println("1〜100の範囲内？: " + (n >= 1 && n <= 100));
        sc.close();
    }
}
