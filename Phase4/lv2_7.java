package Phase4;
import java.util.*;
public class lv2_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int count=0;
        int n = sc.nextInt();
        int arr[] = new int[n];

        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
           if (arr[i]%2!=0) {
            count+=arr[i];
           }
        }
        System.out.println(count);
    }
}
