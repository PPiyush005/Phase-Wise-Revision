/*Take a 4-digit number and check if the first and last digits are equal */
import java.util.*;
public class ph1_lv3_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int i = 0;
        int arr[] = new int[4];
        while (n<0) {
            arr[i]=n/10;
            n=n/10;
            i++;
        }
        if (arr[0]==arr[3]) {
            System.out.println("the first and last digits are equal");
        }
        else{
            System.out.println("the first and last digits are not equal");
        }
    }
    
}