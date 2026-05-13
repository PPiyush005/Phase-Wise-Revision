package Phase4;
import java.util.*;
public class lv1_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int countp=0;
        int countn=0;
        int countz=0;
        int arr[] = new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
            if (arr[i]>0) {
                countp++;
            }
            else if (arr[i]<0) {
                countn++;
            }
            else{
                countz++;
            }
        }
        System.out.println("No. of Positive: "+countp);
        System.out.println("No. of Negative: "+countn);
        System.out.println("Np. of Zero: "+countz);
    }
}