import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    System.out.println("Enter any key : ");
    String ch = sc.next();
      String d = "codingburg";
      while (true){
          if (ch.equals("a")) {
              System.out.println("Sorder saikat");
              break;
          }else if(ch.equals("b")){
              System.out.println("Jemmy Apu");
              break;
          }else if(ch.equals("c")){
              System.out.println("Rezwan Ahmed Raj");
          }else if (ch =="d"){
              System.out.println("CodingBurg "+d);
          }else if(ch=="e"){
              System.out.println("Happy");
          }

      }

}
      }