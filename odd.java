import java.util.Scanner;

public class odd {
    public static void main(String[] args) {

        Scanner ob = new Scanner(System.in);
        while (true) {
            System.out.println("Enter any input : ");

            if(!ob.hasNextInt()){
                System.out.println("Invalid input");
                ob.next();//ob.next() ভুল input কে খেয়ে ফেলে, buffer পরিষ্কার করে।
               continue;
            }
            int a = ob.nextInt();

            if (a % 2 == 0) {
                System.out.println("Even Number.");
            } else if (a % 2 != 0) {
                System.out.println("Odd Number.");
            } else if (a == 0) {
                System.out.println("Zero");
            } else {
                System.out.println("Invalid input");
            }

        }

    }
}
