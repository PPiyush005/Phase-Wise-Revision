package Phase4;
import java.util.*;
public class lv3_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int arr[] = new int[n];
        for(int i =0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        ArrayList<Integer> list = new ArrayList<>();
        int i=0;
        
        while (i!=arr.length) {
            if (arr[i]%2==0) {
                list.add(arr[i]);
                i++;
            }
            i++;
        }
        System.out.println(list);
    }    
}
