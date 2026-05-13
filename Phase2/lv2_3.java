import java.util.*;
public class lv2_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int original=n;
        int rev = 0;

        while (n>0) {
            int digit = n%10;
            rev = rev*10+digit;
            n=n/10; 
        }
        
        if (original==rev) {
            System.out.println("it is an Palindrome number");
        }
        else{
            System.out.println("it is not an palindrome number");
        }
    }
}
