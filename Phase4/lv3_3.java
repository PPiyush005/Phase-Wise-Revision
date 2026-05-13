package Phase4;
import java.util.*;
public class lv3_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int n = sc.nextInt();

        int arr[] = new int[n];
        for(int i =0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int arr2[] = new int[n];
        for(int i=0; i<n; i++){
            if (arr[i]<0) {
                arr2[i]=0;
            }
            else{
                arr2[i]=arr[i];
            }
        }
        for(int i=0; i<n; i++){
            System.out.print(arr2[i]+" ");
        }
    }    
}
