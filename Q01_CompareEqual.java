import java.util.Scanner;

/**
 * Q1_CompareEqual
 * 2つの整数が等しいかどうかを判定します。
 */
public class Q01_CompareEqual {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("整数Aを入力: ");
        int a = sc.nextInt();
        System.out.print("整数Bを入力: ");
        int b = sc.nextInt();
        System.out.println("AとBは等しい？: " + (a == b));
        sc.close();
    }
}
