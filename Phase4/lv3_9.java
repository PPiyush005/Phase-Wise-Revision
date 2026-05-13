package Phase4;
import java.util.*;
public class lv3_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int n = sc.nextInt();

        int arr[] = new int[n];
        for(int i =0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        
        if (n%2==0) {
        int i=0;
        int temp =0;
        while (i<arr.length) {
            temp=arr[i];
            arr[i]=arr[i+1];
            arr[i+1]=temp;
            i+=2;
        } 
        }
        else{
            int temp=0;
            for(int i=0; i<n-1; i+=2){
                temp=arr[i];
                arr[i]=arr[i+1];
                arr[i+1]=temp;
            }
        }
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
    }    
}
