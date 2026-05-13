package Phase4;
import java.util.*;
public class lv3_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i =0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        
        int j=arr.length-1;
        ArrayList<Integer> list = new ArrayList<>();
        
        for(int i=0; i<n; i++){
            list.add(arr[j]);
            j--;
        }
        
        System.out.println(list);
        
        
    }    
}
