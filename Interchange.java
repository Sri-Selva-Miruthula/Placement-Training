///Interchange Rows and Columns

import java.util.Scanner;

class Interchange {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows and columns:");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] arr = new int[r][c];

        System.out.println("Enter matrix elements:");

        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        System.out.println("1. Interchange Rows");
        System.out.println("2. Interchange Columns");

        System.out.println("Enter your choice:");
        int choice = sc.nextInt();

        if(choice == 1) {

            System.out.println("Enter two row indices:");
            int row1 = sc.nextInt();
            int row2 = sc.nextInt();

            for(int j = 0; j < c; j++) {

                int temp = arr[row1][j];
                arr[row1][j] = arr[row2][j];
                arr[row2][j] = temp;
            }

        }

        else if(choice == 2) {

            System.out.println("Enter two column indices:");
            int col1 = sc.nextInt();
            int col2 = sc.nextInt();

            for(int i = 0; i < r; i++) {

                int temp = arr[i][col1];
                arr[i][col1] = arr[i][col2];
                arr[i][col2] = temp;
            }

        }

        else {
            System.out.println("Invalid Choice");
            return;
        }

        System.out.println("Updated Matrix:");

        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}