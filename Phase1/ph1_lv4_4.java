import java.util.*;
public class ph1_lv4_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int hr = sc.nextInt();
        int min = sc.nextInt();

        if (hr>=0 && hr<=12) {
            System.out.println("it is AM");
        }
        else if (hr>12 && hr<24) {
            System.out.println("it is PM");
        }
        else{
            System.out.println("Enter valid time");
        }
    }    
}
