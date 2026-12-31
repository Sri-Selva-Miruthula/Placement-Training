///Inverse of a Matrix 

import java.util.Scanner;

class Inverse {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows and columns:");
        int r = sc.nextInt();
        int c = sc.nextInt();

        if(r != c) {
            System.out.println("Inverse is possible only for square matrices");
            return;
        }

        double[][] arr = new double[r][2*r];

        System.out.println("Enter matrix elements:");

        for(int i = 0; i < r; i++) {
            for(int j = 0; j < r; j++) {
                arr[i][j] = sc.nextDouble();
            }
        }


        for(int i = 0; i < r; i++) {
            for(int j = r; j < 2*r; j++) {
                if(j-r == i)
                    arr[i][j] = 1;
                else
                    arr[i][j] = 0;
            }
        }

        for(int i = 0; i < r; i++) {

            if(arr[i][i] == 0) {
                int k;

                for(k = i+1; k < r; k++) {
                    if(arr[k][i] != 0) {
                        break;
                    }
                }

                if(k == r) {
                    System.out.println("Inverse does not exist");
                    return;
                }

                for(int j = 0; j < 2*r; j++) {
                    double temp = arr[i][j];
                    arr[i][j] = arr[k][j];
                    arr[k][j] = temp;
                }
            }

            double pivot = arr[i][i];

            for(int j = 0; j < 2*r; j++) {
                arr[i][j] = arr[i][j] / pivot;
            }

            for(int k = 0; k < r; k++) {
                if(k != i) {
                    double factor = arr[k][i];

                    for(int j = 0; j < 2*r; j++) {
                        arr[k][j] = arr[k][j] - factor * arr[i][j];
                    }
                }
            }
        }

        System.out.println("Inverse Matrix:");

        for(int i = 0; i < r; i++) {
            for(int j = r; j < 2*r; j++) {
                System.out.printf("%.1f ", arr[i][j]);
            }
            System.out.println();
        }
    }
}