import java.util.Scanner;
public class ph1_lv1_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();

        if (x>y) {
            System.out.println("X is greater");
        }
        else{
            System.out.println("Y is greater");
        }
    }
}
