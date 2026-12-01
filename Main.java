import java.util.ArrayList;
import java.util.Scanner;


public class Main {

    public static double smallerNumber (double num1 ,double num2 , double num3){
        if (num1 < num2 && num1 < num3) {
           System.out.println("The smallest value is " + num1);
            return num1;

        } else if (num2 < num1 && num2 < num3) {
            System.out.println("The smallest value is " + num2);
            return num2;

        } else {
            System.out.println("The smallest value is " + num3);
            return num3;
        } //
    }
    //-----------------------------------
        public static int checkSign (int number){
        if (number < 0){
            System.out.println("it is Negative number ");
        } else if (number > 0) {
            System.out.println("it is Positive number");
        } else {
            System.out.println("it is equal zero ");
        }
            return number;
        }
    //----------------------------------

    public static ArrayList<Character> toList(String text) {
        ArrayList<Character> list = new ArrayList<>();
        for (int i = 0; i < text.length(); i++) {
            list.add(text.charAt(i));
        }
        return list;
    }

    public static boolean checkLength(ArrayList<Character> pass) {
        return pass.size() >= 8;
    }

    public static boolean hasTwoDigits(ArrayList<Character> pass) {
        int count = 0;
        for (int i = 0; i < pass.size(); i++) {
            if (Character.isDigit(pass.get(i))) {
                count++;
            }
        }
        return count >= 2;
    }

    public static boolean onlyLettersAndDigits(ArrayList<Character> pass) {
        for (int i = 0; i < pass.size(); i++) {
            if (!Character.isLetterOrDigit(pass.get(i))) {
                return false;
            }
        }
        return true;
    }


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        /*
        1 - Write a Java method to find the smallest number among three
        numbers.

        Test Data:

        Input the first number: 25

        Input the Second number: 37

        Input the third number: 29

        Expected Output:

        The smallest value is 25.0

        */
        System.out.println("Please Enter First Number : ");
        double num1 = input.nextDouble();

        System.out.println("Please Enter Second Number : ");
        double num2 = input.nextDouble();

        System.out.println("Please Enter third Number : ");
        double num3 = input.nextDouble();

        System.out.println(smallerNumber(num1, num2, num3));

        System.out.println("-----------------------------");
        /*
            2 - Write a Java method that check if the entered number is negative or
            positive or zero.
        */
        System.out.println("Please Enter Number : ");
        int number = input.nextInt();

        System.out.println(checkSign(number));


        System.out.println("-----------------------------");
        /*
        3 - Write a Java method to check whether a string is a valid password.
            Password rules:
            A password must have at least ten characters.
            A password consists of only letters and digits.
            A password must contain at least two digits.

            Expected Output:

            1. A password must have at least eight characters.
            2. A password consists of only letters and digits.
            3. A password must contain at least two digits

            Input a password (You are agreeing to the above Terms and
            Conditions.):
            abcd1234
            Password is valid: abcd1234

            NOTES:
             -use arraylist get varable from user as method
             -make 3 function Arrylist and others inside it
             one to check it is greater or equal 8
             AND one to see if it is have 2 digit or more
             AND one to see only letters and digits
        */

        boolean valid = false;

        System.out.println("1. A password must have at least eight characters.");
        System.out.println("2. A password consists of only letters and digits.");
        System.out.println("3. A password must contain at least two digits.\n");

        do {
            System.out.println("Input a password (You are agreeing to the above Terms and Conditions.):");
            String text = input.nextLine();
            ArrayList<Character> pass = toList(text);

            if (checkLength(pass) && hasTwoDigits(pass) && onlyLettersAndDigits(pass)) {
                valid = true;
                System.out.println("Password is valid: " + text);
            } else {
                System.out.println("Invalid password, try again.\n");
            }
        } while (!valid);
    }

            }
