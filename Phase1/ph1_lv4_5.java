import java.util.*;
public class ph1_lv4_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int age = sc.nextInt();
        int income = sc.nextInt();

        if (age>18 && income>500000) {
            System.out.println("Eligible for TAX");
        }
        else{
            System.out.println("Not Eligible for TAX");
        }
    }
}
