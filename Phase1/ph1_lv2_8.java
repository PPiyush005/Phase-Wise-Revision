import java.util.*;
public class ph1_lv2_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char ch = sc.next().charAt(0);
        if (ch>='a' && ch<='m') {
            System.out.println("it lies between a and m.");
        }
        else{
            System.out.println("it lies between n and z");
        }
    }
}
