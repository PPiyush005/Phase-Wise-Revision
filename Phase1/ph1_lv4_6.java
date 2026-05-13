import java.util.*;
public class ph1_lv4_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();

        if (x>0 && y>0 && x+y<100) {
            System.out.println("both are positive and their sum is less than 100.");
        }
        else{
            System.out.println("both are not positive or their sum is not less than 100.");
        }
    }
}
