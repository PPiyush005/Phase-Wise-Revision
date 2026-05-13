package Phase4;
import java.util.*;
public class lv2_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int n = sc.nextInt();
        int arr[] = new int[n];

        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
           if (arr[i]==x) {
            System.out.println(i);
            break;
           }
        }
    }
}
