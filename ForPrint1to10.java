import java.util.Scanner;

public class ForPrint1to10 {
    public static void main(String[]args){
        for(int i = 1;i<=10;i++){
            System.out.print(" "+i);
        }
        System.out.println(" ");
        for(int i=10;i>=1;i--){
            System.out.print(" "+i);
        }
        System.out.println(" ");
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.print("Enter the number you print 0 to n: ");
            if(!sc.hasNextInt()){
                System.out.println("Invalid Input.Please enter the integer type number.");
                sc.next();
                continue;
            }

            int n = sc.nextInt();
            for(int i=0;i<=n;i++){
                System.out.print(" "+i);
            }
            System.out.println(" ");
            System.out.println("Enter the number that printing n to 0: ");
            if(!sc.hasNextInt()){
                System.out.println("Invalid Input.Please enter the integer type number.");
                sc.next();
                continue;
            }
            int m = sc.nextInt();
            for(int i = m;i>=0;i--){
                System.out.print(" "+i);
            }
            System.out.println(" ");


        }

    }
}
