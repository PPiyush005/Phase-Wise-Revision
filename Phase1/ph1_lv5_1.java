import java.util.*;;
public class ph1_lv5_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();

        if (x>0 && y==0) {
            System.out.println("point lies on X-axis");
        }
        else if (x==0 && y>0) {
            System.out.println("point lies on Y-axis");
        }
        else if (x==0 && y==0) {
            System.out.println("point lies at origin");
        }
    }
}
