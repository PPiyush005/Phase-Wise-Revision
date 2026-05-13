import java.util.*;
public class ph1_lv5_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int day = sc.nextInt();
        int mon = sc.nextInt();

        if (day>0 && day<=30) {
            switch (mon) {
                case 1:
                    System.out.println("valid date");
                    break;
                
                case 2:
                    System.out.println("valid date");
                    break;
                case 3:
                    System.out.println("valid date");
                    break;
                case 4:
                    System.out.println("valid date");
                    break;
                case 5:
                    System.out.println("valid date");
                    break;
                case 6:
                    System.out.println("valid date");
                    break;
                case 7:
                    System.out.println("valid date");
                    break;
                case 8:
                    System.out.println("valid date");
                    break;
                case 9:
                    System.out.println("valid date");
                    break;
                case 10:
                    System.out.println("valid date");
                    break;
                case 11:
                    System.out.println("valid date");
                    break;
                case 12:
                    System.out.println("valid date");
                    break;        
                default:
                    System.out.println("invalid date");
                    break;
            }
        }
        else if (day==31) {
            switch (mon) {
                case 1:
                    System.out.println("valid date");
                    break;
                case 3:
                    System.out.println("valid date");
                    break;
                case 5:
                    System.out.println("valid date");
                    break;
                case 7:
                    System.out.println("valid date");
                    break;
                case 8:
                    System.out.println("valid date");
                    break;
                case 10:
                    System.out.println("valid date");
                    break;
                case 12:
                    System.out.println("valid date");
                    break;    
                default:
                    System.out.println("invalid date");
                    break;
            }
        }
        else{
            System.out.println("Enter valid date");
        }
    }
}
