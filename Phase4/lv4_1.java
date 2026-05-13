package Phase4;
import java.util.*;
public class lv4_1 {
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
        int count =0;
        for(int i=0; i<n; i++){
            if (arr[i]==arr2[i]) {
                count++;
            }
        }

        if (n!=count) {
                System.out.println("They are not equal");
                
            }
            else{
                System.out.println("They are equal");
            }
    }
}
