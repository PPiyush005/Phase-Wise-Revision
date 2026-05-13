import java.util.*;
public class lv5_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for(int i =1; i<=500; i++){
            int rev=0;
            int num = i;
            while (num>0) {
               int digit = num%10;
               rev = rev*10+digit;
               num = num/10;
            }
            if (rev==i) {
                System.out.print(i +" ");
            }
            
        }
    }
}
