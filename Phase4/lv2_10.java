package Phase4;
import java.util.*;
public class lv2_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int count=0;
        int n = sc.nextInt();
        int arr[] = new int[n];

        for(int j =0; j<n; j++){
            arr[j]= sc.nextInt();

        int i=1;
        while(arr[j]>0){
            arr[j]=arr[j]-i;
            i=i+2;
        }
        if (arr[j]==0){
            count++;
        }
        }

        System.out.println(count);
        
    }
}
