package Phase4;
import java.util.*;
public class lv1_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int min = 9999;
        int arr[] = new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
            if (min>=arr[i]) {
                min=arr[i];
            }
        }
        System.out.println(min);
    }
}