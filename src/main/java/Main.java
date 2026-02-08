import java.util.Scanner;  //Scanner import.

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);



       evenOrOdd(3);

       printNumberToN(4);

       daysOfTheWeek(3);

    }

    public static void addTwoNumbers( int a, int b) {

        int sum = a + b;

        System.out.println("Sum of Values = " +  sum);
    }

    public static void evenOrOdd(int c) {

        String result = (c % 2 == 0) ? "Number is Even" : "Number is Odd";
        System.out.println(result); //Print out result

    }

    public static void printNumberToN(int d) {

         for (int i = 1; i <= d; i++){
             System.out.println(i);
         }
    }

    public static void daysOfTheWeek(int e) {

        switch (e){
            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            case 4:
                System.out.println("Thursday");
                break;

            case 5:
                System.out.println("Friday");
                break;

            case 6:
                System.out.println("Saturday");
                break;

            case 7:
                System.out.println("Sunday");
                break;

            default:
                System.out.println("Invalid day");
                break;
        }

    }
}
