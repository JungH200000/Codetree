import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        int temparature = sc.nextInt();

        if (temparature < 0) {
            System.out.println("ice");
        }
        else if (temparature >= 100) {
            System.out.println("vapor");
        }
        else {
            System.out.println("water");
        }
    }
}