import java.util.Scanner;
public class ph1_lv1_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char c = sc.next().charAt(0);

        if (Character.isUpperCase(c)) {
            System.out.println("Upper case");
        }
        else if (Character.isLowerCase(c)) {
            System.out.println("Lower case");
        }
        else if (Character.isDigit(c)) {
            System.out.println("Digit");
        }
        else{
            System.out.println("Spsecial Character");
        }
    }
}
