import java.util.Scanner;
public class ph1_lv1_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();

        if (x%3==0 && x%5==0) {
            System.out.println("Divisible by 3 & 5.");
        }
        else{
            System.out.println(" not Divisible by 3 & 5.");
        }
    }
}
