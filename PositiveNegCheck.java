import java.util.Scanner;

public class PositiveNegCheck {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Enter any number : ");
            if(!sc.hasNextDouble()){
                System.out.println("Invalid input");
                sc.next();
                continue;
            }
            double a = sc.nextDouble();
            if(a<0){
                System.out.println("Number is Negative.");
            }else if(a>0){
                System.out.println("Number is Positive.");
            }else{
                System.out.println("Number is Zero.");
            }

        }
    }
}
