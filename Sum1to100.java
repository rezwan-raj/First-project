import java.util.Scanner;

public class Sum1to100 {
    public static void main(String []args){
        int sum=0;
        for(int i = 1;i<=100;i++){
            sum=sum+i;

        }
        System.out.println(" "+sum);

        Scanner sc= new Scanner(System.in);
        System.out.println("Enter any inter to sum: ");
        int a = sc.nextInt();
        for(int i =1;i<=a;i++){
            a =a+i;
        }
        System.out.println("sum is : "+a);

    }
}
