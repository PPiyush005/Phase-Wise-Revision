import java.util.*;
public class lv3_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int a = sc.nextInt();
        int b = sc.nextInt();
        
        for(int i =1; i<=a*b; i++){
            if (i%a==0 && i%b==0) {
               System.out.print("LCM: "+ i);
               break;
            }
        }
    }
}
