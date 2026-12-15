import java.util.Scanner;

public class Season {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.print("Ayin nomresini daxil edin: ");
        int month = scan.nextInt();
        switch (month){
            case 12,1,2:
                System.out.println("Qis");
                break;
            case 3,4,5:
                System.out.println("Yaz");
                break;
            case 6,7,8:
                System.out.println("Yay");
                break;
            case 9,10,11:
                System.out.println("Payiz");
                break;
            default:
                System.out.println("Yalnis ay nomresi");
        }

    }
}
