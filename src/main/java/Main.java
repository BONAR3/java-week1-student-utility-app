import java.util.Scanner;  //Scanner import.

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true){

            System.out.println();
            System.out.println("===== STUDENT UTILITY APP =====");
            System.out.println("1. Add two numbers\n" +
                    "2, Check if a number is EVEN or ODD\n" +
                    "3. Print numbers from 1 to N\n" +
                    "4. Display day of the week\n" +
                    "5. Exit\n" +
                    "Enter your choice");
            int value = scanner.nextInt();

            if (value == 1){
                System.out.println("Input first number");
                int a = scanner.nextInt();

                System.out.println("Input second number");
                int b = scanner.nextInt();

                addTwoNumbers(a,b);
            }
            else if (value == 2){
                System.out.println("Input number");
                int a = scanner.nextInt();

                evenOrOdd(a);
            }
            else if (value == 3){
                System.out.println("Input value of N");
                int a = scanner.nextInt();

                printNumberToN(a);
            }
            else if (value == 4) {
                System.out.println("Input a number from 1-7");
                int a = scanner.nextInt();

                daysOfTheWeek(a);
            }
            else if (value == 5) {
                System.out.println("Thank you for using the app");
                break;
            }


        }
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
