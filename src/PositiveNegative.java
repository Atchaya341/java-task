import java.util.Scanner;

public class PositiveNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value");
        int a = sc.nextInt();
        if(a>0){
            System.out.println("given number is positive");
        }
        else{
            System.out.println("given number is negative");
        }


    }

}
