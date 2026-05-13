import java.util.*;
public class lv5_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int org = n;
        int max=0;
        int min=9;
        while (n>0) {
            int digit  = n%10;
            if (max<digit) {
                max=digit;
            }
            n=n/10;
        }
        System.out.println("Maximum: "+ max);

        while (org>0) {
        
            int digit = org%10;
            if (min>digit) {
                min=digit;
            }
            org=org/10;
        }
        System.out.println("Minimum: "+ min);
    }
}
