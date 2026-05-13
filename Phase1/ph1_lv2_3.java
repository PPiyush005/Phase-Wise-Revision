import java.util.*;
public class ph1_lv2_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int marks = sc.nextInt();

        if (marks>=90) {
            System.out.println("O");
        }
        else if (marks>=80 && marks<90) {
            System.out.println("E");
        }
        else if (marks>=70 && marks<=80) {
            System.out.println("A");
        }
        else{
            System.out.println("F");
        }
    }
}
