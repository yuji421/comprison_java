import java.util.Scanner;

/**
 * Q05_IsAdult
 * 入力された年齢が20歳以上かどうかを判定します。
 */
public class Q05_IsAdult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("年齢を入力: ");
        int age = sc.nextInt();
        System.out.println("成人ですか？: " + (age >= 20));
        sc.close();
    }
}
