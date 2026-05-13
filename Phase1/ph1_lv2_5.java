import java.util.*;
public class ph1_lv2_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hour = sc.nextInt();

        if (hour>=0 && hour<12) {
            System.out.println("Good Morning");
        }
        else if (hour>=12 && hour<=16) {
            System.out.println("Good Afternoon");
        }
        else if (hour>=17 && hour<=20) {
            System.out.println("Good Evening");
        }
        else{
            System.out.println("Good Night");
        }
    }
}
