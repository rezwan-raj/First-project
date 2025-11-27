import java.util.Scanner;

public class SmallBigNumber {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        while(true){
            System.out.println("Enter first number :  ");


            if(!sc.hasNextFloat()){

                System.out.println("wrong input");
                sc.next();
                continue;
            }
            float a = sc.nextFloat();
            System.out.println("Enter Second number : ");
            if(!sc.hasNextFloat()){

                System.out.println("wrong input");
                sc.next();
                continue;
            }

            float b = sc.nextFloat();
            if(a>b){
                System.out.println("number one is grather than number two.");
            }else if(a<b){
                System.out.println("number one is less than number two.");
            }else{
                System.out.println("number is equal.");
            }
        }
    }
}
