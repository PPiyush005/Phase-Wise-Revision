package Patterns;

public class pattern10 {
    public static void main(String[] args) {
        int num=1;
        for(int i =1; i<=7; i++){
            for(int j =1; j<=i; j++){
                System.out.print(num % 10 + " ");
                num++;
            }
            System.out.println();
        }
    }
}
