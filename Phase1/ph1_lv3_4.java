//Check whether a given integer is single-digit, double-digit, or multi-digit.
import java.util.*;
public class ph1_lv3_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int count = 0;
        while (n>0) {
            n=n/10;
            count++;
        }
        if (count == 1) {
            System.out.println("Single Digit");
        }
        else if (count == 2) {
            System.out.println("Double Digit");
        }
        else if (count>2){
            System.out.println("Multi Digit");
        }
    }
}
