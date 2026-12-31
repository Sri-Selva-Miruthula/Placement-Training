import java.util.Scanner;

public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int max = Integer.MIN_VALUE, second = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            int count = 0;

            for (int j = 0; j < n; j++) {
                if (a[i] == a[j]) {
                    count++;
                }
            }

            if (count == 1) {
                if (a[i] > max) {
                    second = max;
                    max = a[i];
                } else if (a[i] > second) {
                    second = a[i];
                }
            }
        }

        if (second == Integer.MIN_VALUE)
            System.out.println("Second largest does not exist");
        else
            System.out.println(second);
    }
}