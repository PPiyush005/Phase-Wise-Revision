import java.util.Scanner; 
public class ph1_lv2_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a%2==0 && b%2==0) {
            System.out.println("Both are EVEN!!!");
        }
        else if (a%2!=0 && b%2!=0) {
            System.out.println("Both are ODD!!!");
        }
        else{
            System.out.println("One is EVEN and One is ODD");
        }
    }
}
