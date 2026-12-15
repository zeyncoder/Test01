package arraytest;

import java.util.Scanner;

public class Arrays {
    public static void main(String[] args) {
        int[] numbers={7,27,6,8,9,11,2,4,3,20};
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]+" ");

        }

        int sum=0;
        for (int i = 0; i < numbers.length; i++) {
            sum+=numbers[i];
        }
        System.out.println();
        System.out.println("Sum " + sum );
        double average = (double) sum / numbers.length;
        System.out.println("average " + average);

        int evenCount = 0;
        int oddCount = 0;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }
        System.out.println("Even: " + evenCount);
        System.out.println("Odd  " + oddCount);


        int max = numbers[0];
        int min = numbers[0];

        for (int i = 1; i < numbers.length; i++) {

            if (numbers[i] > max) {
                max = numbers[i];
            }

            if (numbers[i] < min) {
                min = numbers[i];
            }
        }

        System.out.println("Max " + max);
        System.out.println("Min " + min);

        System.out.println("reverse");

        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.print(numbers[i] + " ");
        }

        Scanner sc=new Scanner(System.in);
        System.out.println();
        System.out.print("Number: ");
        int search = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] == search) {
                System.out.println("Indeks: " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Tapilmadi");
        }
    }

}
