import java.util.*;
public class ph1_lv5_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num =sc.nextInt();
        int sum=0;
        int mul=1;
        while (num>0) {
            sum+=num%10;
            mul*=num%10;
            num=num/10;
        }
        if (sum>mul) {
            System.out.println("sum of its digits is greater than the product of its digits.");
        }
        else{
            System.out.println("sum of its digits is not greater than the product of its digits.");
        }
    }    
}
