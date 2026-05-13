import java.util.*;
public class ph1_lv3_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int i = 1;

        while (n>0) {
            n=n-i;
            i=i+2;
        }
        if (n==0) {
            System.out.println("Perfect Square");
        }
        else{
            System.out.println("Not a Perfect Square");
        }
    }
}
