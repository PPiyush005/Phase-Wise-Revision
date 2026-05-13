import java.util.*;
public class lv2_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int prev = 0;
        int curr = 1;
        int next = 0;
        int temp = 0;
        int sum = 0;
    
        for(int i=2;i<n;i++){
            next = prev+curr;
            sum+=next;
            temp = prev;
            prev = curr;
            curr = next;
        }
        System.out.println(sum+1);
        
    }
}
