//Take a character and check if it is a letter, a digit, or neither.
import java.util.*;
public class ph1_lv4_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char ch = sc.next().charAt(0);
        
        if (ch >= 'a' && ch<='z') {
            System.out.println("It is a letter");
        }
        else if (ch>='0' && ch<='9') {
            System.out.println("It is Digit");
        }
        else{
            System.out.println("NEITHER");
        }
    }    
}
