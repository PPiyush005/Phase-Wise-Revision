package Phase4;
import java.util.*;
public class lv1_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
            if (arr[i]>k) {
                System.out.print(arr[i]+" ");
            }
        }
    }
}