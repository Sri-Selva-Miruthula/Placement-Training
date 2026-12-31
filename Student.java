import java.util.Scanner;

abstract class Student {

    abstract void calculateGrade(int score);
}

class Result extends Student {

    void calculateGrade(int score) {

        if (score >= 90) {
            System.out.println("Grade A");
        }
        else if (score >= 80) {
            System.out.println("Grade B");
        }
        else if (score >= 70) {
            System.out.println("Grade C");
        }
        else if (score >= 50) {
            System.out.println("Grade D");
        }
        else {
            System.out.println("Fail");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Score: ");
        int score = sc.nextInt();

        Result r = new Result();

        r.calculateGrade(score);
    }
}