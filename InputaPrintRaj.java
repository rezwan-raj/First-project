import java.util.Scanner;

public class InputaPrintRaj {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("Enter any character: ");
            if(!sc.hasNext()){
                System.out.println("wrong input.");
                sc.next();
                continue;
            }
            String a = sc.next();
            if(a.equals("a")){
                System.out.println("p");
            }else if(a.equals("b")){
                System.out.println("Raj");
            }else{
                System.out.println("Please input a or b");
            }
        }
    }
}
