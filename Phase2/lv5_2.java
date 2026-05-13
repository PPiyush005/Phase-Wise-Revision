import java.util.*;
public class lv5_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for(int i=1; i<=500; i++){
            if (i%7==0 && i%5!=0) {
                System.out.print(i+" ");
            }
        }
    }
}
