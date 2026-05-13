import java.util.*;
public class ph1_lv4_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();

        if (n%3==0) {
            System.out.println("FIZZ");
        }
        else if (n%5==0) {
            System.out.println("BUZZ");
        }
        else if (n%15==0) {
            System.out.println("FizzBuzz");
        }
    }
}