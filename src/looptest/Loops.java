package looptest;
import java.math.BigInteger;
import java.util.Scanner;

public class Loops {
    public static void main(String[] args) {


        for (int i = 1; i <= 20; i++) {
            System.out.println(i);
        }
        System.out.println("------");



        int sum = 0;
        for (int i = 2; i <= 100; i+=2) {
            sum += i;
        }
        System.out.println("Cut ededlerin cemi: " + sum);
        System.out.println("-----");



        BigInteger numbers = BigInteger.ONE;

        for (int i = 1; i <= 100; i+=2) {
                numbers = numbers.multiply(BigInteger.valueOf(i));

        }
        System.out.println("Tek ededlerin hasili: " + numbers);

        System.out.println("----");



        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
        System.out.println("------");



        int sumSquares = 0;

        for (int i = 1; i <= 100; i++) {
            sumSquares += i * i;
        }

        System.out.println("Kvadratlarin cemi: " + sumSquares);
        System.out.println("-----");

        Scanner sc = new Scanner(System.in);

        System.out.print("daxil edin: ");
        int n = sc.nextInt();

        BigInteger factorial = BigInteger.ONE;

        for (int i = 1; i <= n; i++) {
            factorial = factorial.multiply(BigInteger.valueOf(i));
        }

        System.out.println(n + "! = " + factorial);

    }
}