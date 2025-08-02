import java.util.Scanner;

/**
 * Q09_CompareStringLength
 * 2つの文字列の長さを比較し、長い方を表示します。
 */
public class Q09_CompareStringLength {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("文字列1: ");
        String s1 = sc.nextLine();
        System.out.print("文字列2: ");
        String s2 = sc.nextLine();
        if (s1.length() > s2.length()) {
            System.out.println("1番目の方が長い");
        } else if (s1.length() < s2.length()) {
            System.out.println("2番目の方が長い");
        } else {
            System.out.println("同じ長さです");
        }
        sc.close();
    }
}
