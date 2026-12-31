/// count alphabets, numbers, and special character

import java.util.Scanner;

class Count {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        int alphabets = 0;
        int numbers = 0;
        int special = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
                alphabets++;
            }
            else if (ch >= '0' && ch <= '9') {
                numbers++;
            }
            else if (ch != ' ') {
                special++;
            }
        }

        System.out.println("Alphabets: " + alphabets);
        System.out.println("Numbers: " + numbers);
        System.out.println("Special Characters: " + special);
    }
}