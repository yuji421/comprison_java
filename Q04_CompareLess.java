import java.util.Scanner;

/**
 * Q04_CompareLess
 * 入力値が0未満（マイナス）かを判定します。
 */
public class Q04_CompareLess {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("数値を入力: ");
        int n = sc.nextInt();
        System.out.println("負の数ですか？: " + (n < 0));
        sc.close();
    }
}
