import java.util.Scanner;

public class LoginSystem {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Enter username: ");
            if(!sc.hasNextLine()){
                System.out.println("Invalid user name.");
                sc.next();
                continue;
            }
            String user = sc.nextLine();
            System.out.println("Enter password: ");
            if(!sc.hasNextLine()){
                System.out.println("Invalid user name.");
                sc.next();
                continue;
            }
            String pass = sc.nextLine();

            if(user.equals("rezwan")){
                if(pass.equals("raj@123")){
                    System.out.println("Login Success.");
                }else {
                    System.out.println("Invalid pass key ");
                }
            }
            else if(!user.equals("rezwan")){
                if(pass.equals("raj@123")){
                    System.out.println("worng user name.");
                }
            }
            else{

                System.out.println("Invalid user name and password.");

            }


        }
    }
}
