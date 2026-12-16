package arraylevel2;

import java.util.Scanner;

public class ArrScan {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numbers = {10, 20, 30, 40, 50};

        System.out.print("Birinci indeksi daxil edin: ");
        int first = sc.nextInt();

        System.out.print("Ikinci indeksi daxil edin: ");
        int second = sc.nextInt();

        int temp = numbers[first];

        numbers[first] = numbers[second];

        numbers[second] = temp;

        System.out.println("Yeni array:");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
    }
}

