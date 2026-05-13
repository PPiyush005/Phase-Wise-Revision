package Phase4;
import java.util.*;
public class lv4_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int arr[] = new int[n];
        for(int i =0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int arr2[] = new int[n];
        for(int i=0; i<n; i++){
            arr2[i]=sc.nextInt();
        }

        int i=0;
        int j=0;
        while (i!=arr.length) {
            if (arr2[j]==arr[i]) {
                j++;
                i++;
            }
            else{
                System.out.println("They are not equal");
                break;
            }
        }
    }
}
