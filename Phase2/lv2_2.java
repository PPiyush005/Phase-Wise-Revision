import java.util.*;
public class lv2_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int temp = 0;
        while (n>0) {
            temp = n%10;
            System.out.print(temp);
            n=n/10;
        }
    }
}
