import java.util.Scanner;

/**
 * Q08_CompareThreeNumbers
 * 入力された3つの数値の中で最大のものを表示します。
 */
public class Q08_CompareThreeNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("A: ");
        int a = sc.nextInt();
        System.out.print("B: ");
        int b = sc.nextInt();
        System.out.print("C: ");
        int c = sc.nextInt();
        int max = a;
        if (b > max) max = b;
        if (c > max) max = c;
        System.out.println("最大値: " + max);
        sc.close();
    }
}
