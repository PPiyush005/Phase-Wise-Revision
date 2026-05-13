/*Take a number and print whether it’s positive, negative, or zero. */
import java.util.*;
public class ph1_lv1_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();

        if (x>0) {
            System.out.println("POSITIVE!!!");
        }
        else if (x<0) {
            System.out.println("NEGATIVE");
        }
        else{
            System.out.println("ZERO");
        }
    }
}
