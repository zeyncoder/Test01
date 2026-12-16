package arraylevel2;

public class ArrEven {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8};

        int[] even = new int[numbers.length];

        int j = 0;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] % 2 == 0) {
                even[j] = numbers[i];
                j++;
            }
        }

        for (int i = 0; i < j; i++) {
            System.out.print(even[i] + " ");
        }
    }
}
