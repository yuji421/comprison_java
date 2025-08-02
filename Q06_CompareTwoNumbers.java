import java.util.Scanner;

/**
 * Q06_CompareTwoNumbers
 * 2つの数の大小を比較して結果を表示します。
 */
public class Q06_CompareTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("数値Aを入力: ");
        int a = sc.nextInt();
        System.out.print("数値Bを入力: ");
        int b = sc.nextInt();
        if (a > b) {
            System.out.println("AはBより大きい");
        } else if (a < b) {
            System.out.println("AはBより小さい");
        } else {
            System.out.println("AとBは等しい");
        }
        sc.close();
    }
}
