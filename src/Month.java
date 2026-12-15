import java.util.Scanner;

public class Month {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.print("Ayin nomresini daxil edin: ");
        int month=scanner.nextInt();
        switch (month) {
            case 1, 3, 5, 7, 8, 10, 12:
                System.out.println("31 gun");
                break;
            case 4, 6, 9, 11:
                System.out.println("30 gun");
                break;
            case 2:
                System.out.println("28 ve ya 29 gun");
                break;

            default:
                System.out.println("Yanlis ay nomresi!");
        }
    }
}
