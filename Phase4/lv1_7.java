package Phase4;
import java.util.*;
public class lv1_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int countE=0;
        int countO=0;
        int arr[] = new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
            if (arr[i]%2==0) {
                countE++;
            }
            else{
                countO++;
            }
        }
        System.out.println("No. of Even: "+countE);
        System.out.println("No. of Odd: "+countO);
        
    }
}