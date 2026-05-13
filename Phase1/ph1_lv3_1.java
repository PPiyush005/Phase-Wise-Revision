import java.util.*;
public class ph1_lv3_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int arr[] = new int[3];
        int rem = 0, m=10, i=0;
        while (n>0) {
            rem = n%m;
            arr[i]=rem/(m/10);
            n=n/10;
            i++;
        }

        if (arr[0]==arr[1] && arr[1]==arr[2]) {
            System.out.println("All equal");
        }
        else if (arr[0]!=arr[1] && arr[1]!=arr[2] && arr[0]!=arr[2]) {
            System.out.println("All distinct");
        }
        else{
            System.out.println("Two are same");
        }
    }
}
