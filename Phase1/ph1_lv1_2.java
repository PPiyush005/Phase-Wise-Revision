/*Check if a number is even or odd. */
import java.util.Scanner;
public class ph1_lv1_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            int x = sc.nextInt();

            if (x%2==0) {
                System.out.println("EVEN");
            }
            else{
                System.out.println("ODD");
            }
    }
}
