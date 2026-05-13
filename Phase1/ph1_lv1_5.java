import java.util.*;
public class ph1_lv1_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        
        if ((x%400==0)|| (x%4==0 && x%100!=0)) {
            if (x%400!=0) {
                System.out.println("It's a leap year.");
            }
        }
        else{
            System.out.println("It is not a leap year.");
        }
    }
}
