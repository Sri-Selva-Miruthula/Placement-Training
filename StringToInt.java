//get string array input

import java.util.Scanner;

class StringToInt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();

        input = input.replace("[", "").replace("]", "").replace("'", "").replace("\"", "");

        String[] arr = input.split(",");

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            int num = Integer.parseInt(arr[i].trim());
            sum = sum + num;
        }

        System.out.println(sum);
    }
}