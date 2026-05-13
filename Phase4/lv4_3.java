package Phase4;
import java.util.*;
public class lv4_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i =0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int m = sc.nextInt();
        int arr2[] = new int[m];
        for(int i=0; i<n; i++){
            arr2[i]=sc.nextInt();
        }

        ArrayList<Integer> list = new ArrayList<>();

        for(int i=0;i<n; i++){
            list.add(arr[i]);
        }
        for(int i=0;i<m; i++){
            list.add(arr2[i]);
        }
        System.out.println(list);
    }
}
