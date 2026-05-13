import java.util.*;
public class ph1_lv3_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n>=100 && n<=999) {
            System.out.println("it is in the given range");
        }
        else{
            System.out.println("it is not in the given range");
        }
    }
}
