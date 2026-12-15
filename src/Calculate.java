
import java.util.Scanner;

public class Calculate {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("1-ci ededi daxil edin");
        double a = sc.nextDouble();
        System.out.println("2-ci ededi daxil edin");
        double b=sc.nextDouble();
        System.out.print("Emeliyyati daxil edin (+, -, *, /): ");
         char operation = sc.next().charAt(0);
         switch (operation){
             case '+':
                 System.out.println(a+b);
                 break;
             case '-':
                 System.out.println(a-b);
                 break;
             case '*':
                 System.out.println(a*b);
                 break;
             case'/':
                 if (b!=0) {
                 System.out.println(a/b);
         }else {
                     System.out.println("Sifira bolmek olmaz");
                 }
                 break;
             default:
                 System.out.println("Yalnis emeliyyat");
                 }


    }
}