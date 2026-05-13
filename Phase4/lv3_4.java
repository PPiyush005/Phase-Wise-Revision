package Phase4;
import java.util.*;
public class lv3_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int arr[] = new int[n];
        for(int i =0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int arr2[] = new int[n];
        for(int i=0; i<n; i++){
            if (arr[i]%2==0) {
                arr2[i]=1;
            }
            else{
                arr2[i]=0;
            }
        }
        for(int i=0; i<n; i++){
            System.out.print(arr2[i]+" ");
        }
    }    
}
