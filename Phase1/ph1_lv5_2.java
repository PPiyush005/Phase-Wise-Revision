import java.util.*;
public class ph1_lv5_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int hypo = sc.nextInt();
        int base = sc.nextInt();
        int high = sc.nextInt();

        if (hypo*hypo == (base*base + high*high)) {
            System.out.println("It is an pythogorean triplet");
        }
        else{
            System.out.println("It is not an pythogorean triplet");
        }
    }
}
