import java.util.*;
public class lv5_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        for(int i=1; i<=100 ; i++){
            int sum=0;
            int num = i;
            while (num>0) {
                int digit = num%10;
                sum+=digit;
                num = num/10;
            }
            if (sum%2==0) {
                System.out.print(i +" ");
            }
        }

    }
}
