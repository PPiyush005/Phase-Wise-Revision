import java.util.*;
public class ph1_lv5_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();

        if ((n2/n1)==(n3/n2)) {
            System.out.println("it is an geometric progression");
        }
        else {
            System.out.println("it is not an geometric progression");
        }
    }
}
