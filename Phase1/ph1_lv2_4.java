import java.util.*;
public class ph1_lv2_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a%b==0 || b%a==0) {
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
    }
}
