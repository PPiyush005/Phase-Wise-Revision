import java.util.*;
public class ph1_lv2_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int age = sc.nextInt();

        if (age>18) {
            System.out.println("Please VOTE!!!");
        }
        else {
            System.out.println("Do not VOTE!!!");
        }
    }
}
