import java.util.Scanner;

public class Letter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("sait herf daxil edin");
        char letter = scanner.next().toLowerCase().charAt(0);
        switch (letter) {
            case 'a', 'ı', 'o', 'u' -> System.out.println("Qalin sait");
            case 'e', 'ə', 'i', 'ö', 'ü' -> System.out.println("Ince sait");
            default -> System.out.println("Sait deyil");
        }
    }
}
