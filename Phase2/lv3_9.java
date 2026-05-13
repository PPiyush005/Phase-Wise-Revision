import java.util.*;
public class lv3_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int a = sc.nextInt();
        int d = sc.nextInt();

        for(int i =1; i<=n; i++){
            System.out.print(a + " ");
            a+=d;
        }
    }
}
