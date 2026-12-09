import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int e = sc.nextInt();

        // a > b
        if (a > b) {
            System.out.println(1);
        } else {
            System.out.println(0);
        }

        // a > c
        if (a > c) {
            System.out.println(1);
        } else {
            System.out.println(0);
        }

        // a > d
        if (a > d) {
            System.out.println(1);
        } else {
            System.out.println(0);
        }

        // a > e
        if (a > e) {
            System.out.println(1);
        } else {
            System.out.println(0);
        }
    }
}