import java.util.Scanner;

public class AgeinputVoter {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("Enter an age: ");
            if(!sc.hasNextFloat()){
                System.out.println("Please enter float number: ");
                sc.next();
                continue;
            }
            float age = sc.nextFloat();
            if(age>=18){
                System.out.println("voted");
            }else if(age<18){
                System.out.println("not voted");
            }
        }
    }
}
