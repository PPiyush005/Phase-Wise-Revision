//Check if an amount can be evenly divided into 2000, 500, and 100 currency notes.
import java.util.*;
public class ph1_lv3_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        
        if (n%500==0) {
            System.out.println("Possible");
        }
        else {
            System.out.println("Not possible");
        }
    }
}
