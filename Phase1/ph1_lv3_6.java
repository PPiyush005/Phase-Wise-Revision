//Take coordinates (x, y) and determine which quadrant the point lies in.
import java.util.*;
public class ph1_lv3_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();

        if (x<0 && y>0) {
            System.out.println("First Quadrant");
        }
        else if (x>0 && y>0) {
            System.out.println("Second Quadrant");
        }
        else if(x<0 && y>0){
            System.out.println("Third Quadrant");
        }
        else if (x>0 && y<0) {
            System.out.println("Fourth Quadrant");
        }
    }
}
