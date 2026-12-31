///Check Sparse Matrix

import java.util.Scanner;

class Sparse {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows and columns:");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] arr = new int[r][c];

        int zero = 0;
        int nonzero = 0;

        System.out.println("Enter matrix elements:");

        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {

                arr[i][j] = sc.nextInt();

                if(arr[i][j] == 0) {
                    zero++;
                }
                else {
                    nonzero++;
                }
            }
        }

        System.out.println("Matrix:");

        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        if(zero > nonzero) {
            System.out.println("Sparse Matrix");
        }
        else {
            System.out.println("Not a Sparse Matrix");
        }
    }
}