import java.util.*;
public class ph1_lv5_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        int i=0;
        int arr[]  = new int[3];

        while (num>0) {
            arr[i] = num%10;
            num=num/10;
            i++;
        }

        if ((arr[0]+arr[2]==arr[1])) {
            System.out.println("sum of the first and last digit equals the middle digit.");
        }
        else{
            System.out.println("sum of the first and last digit not equals the middle digit.");
        }
    }
}
