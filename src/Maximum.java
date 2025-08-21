import java.util.Scanner;

public class Maximum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the a value:");
        int a = sc.nextInt();
        System.out.println("enter the b value:");
        int b = sc.nextInt();
        if(a>b){
            System.out.println("A is Maximum");
        }
        else if(b>a) {
            System.out.println("B is Maximum");

        }
        else {
            System.out.println("both are  equal");
        }
    }
}
