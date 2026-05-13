import java.util.*;
public class ph1_lv5_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();

        if ((n3-n2)==(n2-n1)) {
            System.out.println("it is in arithmetic progression");
        }
        else{
            System.out.println("it is not in arithmetic progression");
        }

    }
}
