package Phase4;
import java.util.*;
public class lv2_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count=0;
        int n = sc.nextInt();
        int arr[] = new int[n];

        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        for(int i=1; i<Math.sqrt(arr[i]); i++){
            if (arr[i-1]%i==0) {
                count++;
            }
        }
        
    }
}
