import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        //Q1
        System.out.println("Q1=============================");
        try {
            System.out.println("please enter number 1");
            int number1 = s.nextInt();
            System.out.println("please enter number 2");
            int number2 = s.nextInt();

            int sum = number1 + number2;
            int sub = number1 - number2;
            int multiply = number1 * number2;

            System.out.println(" sum of numbers =" + sum);
            System.out.println("substraction of numbers =" + sub);
            System.out.println("multiplication of numbers =" + multiply);
            try {
                System.out.println("division of numbers = " + div(number1, number2));
                System.out.println("module of numbers = " + mod(number1, number2));

            } catch (ArithmeticException e) {
                System.out.println(e.getMessage());
            }
        } catch (InputMismatchException e) {
            System.out.println("not valid input ,, Please enter a number!!!!");
        }

        //Q2
        System.out.println("Q2=============================");

        try {
            System.out.println("please enter a number");
            int num = s.nextInt();
            for (int i = 1; i <= 10; i++) {
                System.out.println(num * i);
            }
        } catch (InputMismatchException e) {
            System.out.println("not valid input ,, Please enter a number!!!!");
        }

        //q3
        System.out.println("Q3=============================");

        try {
            System.out.println("enter the radius of the circle");
            double rad = s.nextDouble();
            double per = rad * 2 * 13.4;
            double area = 13.4 * (rad * rad);
            System.out.println("perimeter is " + per);
            System.out.println("area is" + area);
        } catch (InputMismatchException e) {
            System.out.println("not valid input ,, Please enter a number!!!!");
        }

        //Q4
        System.out.println("Q4=============================");

        try {
            System.out.println("enter the amount of integers");
            int amount = s.nextInt();
            int suum = 0;
            for (int i = 1; i <= amount; i++) {
                System.out.println("please enter number" + i);
                int numbers = s.nextInt();
                suum += numbers;
            }
            double average = suum / amount;
            System.out.println("average of numbers = " + average);
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("not valid input ,, Please enter a number!!!!");
        }


        //Q5:
        System.out.println("Q5=============================");

        try {
            System.out.println("Enter the first number");
            int n1 = s.nextInt();
            System.out.println("Enter the second number");
            int n2 = s.nextInt();
            System.out.println("enter the third number");
            int n3 = s.nextInt();
            s.nextLine();
            checkSum(n1, n2, n3);
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("not valid input ,, Please enter a number!!");
        }


        //Q6:
        System.out.println("Q6=============================");

            System.out.println("enter a word");
            String str = s.nextLine();
            String revers = "";
            for (int i = str.length() - 1; i > str.indexOf(i); i--) {
                System.out.print(str.charAt(i));
            }
            System.out.println(revers);

        //َQ7:
        System.out.println("Q7=============================");

        try {
            System.out.println("input a number");
            int numberr = s.nextInt();
            checkEven(numberr);
        }catch (InputMismatchException e){
            System.out.println("not valid input ,, Please enter a number!!");
        }

        //Q8:
        System.out.println("Q8=============================");

        try {
            System.out.println("enter the temperature in centigrade ");
            int temp = s.nextInt();
            double feh = (temp * 1.8) + 32;
            System.out.println("temperature in fahrenheit = " + feh);
            s.nextLine();
        }catch (InputMismatchException e){
            System.out.println("not valid input ,, Please enter a number!!!!");
        }
        s.nextLine();

        //Q9
        System.out.println("Q9=============================");

        try {
            System.out.println("enter a word");
            String word = s.nextLine();
            System.out.println("enter a number");
            int ind = s.nextInt();
            System.out.println(word.charAt(ind));
        }catch (StringIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }catch (InputMismatchException e){
            System.out.println("not valid input ,, Please enter a number!!!!");
        }

        //Q10
        System.out.println("Q10=============================");

        try {
            System.out.println("please enter the length of your rectangle");
            double length = s.nextDouble();
            System.out.println("please enter the width of your rectangle");
            double width = s.nextDouble();
            double area2 = length * width;
            double pe = 2 * (length + width);
            System.out.println("areae of rectangle = " + area2);
            System.out.println("perimeter of rectangle = " + pe);
        }catch (InputMismatchException e){
            System.out.println("not valid input ,, Please enter a number!!");
        }

        //Q11
        System.out.println("Q11=============================");

        try {
            System.out.println("enter the first integer");
            int int1 = s.nextInt();
            System.out.println("enter the second integer");
            int int2 = s.nextInt();
            checkNum(int1, int2);
        }catch (InputMismatchException e){
            System.out.println("not valid input ,, Please enter a number!!");
        }

        //Q12
        System.out.println("Q12=============================");

        try {
            System.out.println("input seconds");
            int sec = s.nextInt();
            int hours = sec / 3600;
            int min = (sec % 3600) / 60;
            int seconds = sec % 60;
            System.out.println(hours + ":" + min + ":" + seconds);
        }catch (InputMismatchException e){
            System.out.println("not valid input ,, Please enter a number!!");
        }

        //Q13
        System.out.println("Q13=============================");

        int first = 0;
        boolean equal = true;
        try {
            for (int i = 1; i <= 4; i++) {
                System.out.println("enter number" + i);
                int number = s.nextInt();
                if (i == 1) {
                    first = number;
                }
                if (number != first) {
                    equal = false;
                }
            }
            if (equal) System.out.println("numbers are equal");
            else System.out.println("numbers are not equal ");
        }catch (InputMismatchException e){
            System.out.println("not valid input ,, Please enter a number!!");
        }


        //Q14
        System.out.println("Q14=============================");

        try {
            System.out.println("please enter a number");
            int n0 = s.nextInt();
            numStat(n0);
        }catch (InputMismatchException e){
            System.out.println("not valid input ,, Please enter a number!!");
        }

        //Q15
        System.out.println("Q15=============================");

        int positive=0;
        int negative=0;
        int zero=0;
        try {
            System.out.println("enter numbers ( enter -1 to stop)");
            int test = s.nextInt();
            while (test != -1) {
                String result = Test(test);
                if (result.equals("positive")) {
                    positive++;
                } else if (result.equals("negative")) {
                    negative++;
                } else {
                    zero++;
                }
                test = s.nextInt();
            }
            System.out.println(positive + " positive");
            System.out.println(negative + "negative");
            System.out.println(zero + "zero");
        }catch (InputMismatchException e){
            System.out.println("not valid input ,, Please enter a number!!");
        }
        s.nextLine();

        //Q16
        System.out.println("Q16=============================");

        System.out.println("enter a number ");
        String rev = s.nextLine();
        String reversee = "";

        for (int d = rev.length() - 1; d > rev.indexOf(d); d--) {
            System.out.print(rev.charAt(d));

        }
        System.out.print(reversee);
        System.out.println();

        //Q17 InputMismatchException,,^
        System.out.println("Q17=============================");

        try {
            System.out.println("enter the number (enter -1 to stop)");
            int number = s.nextInt();
            int smallest = number;
            int largest = number;
            while (number != -1) {
                if (number > largest) largest = number;
                if (number < smallest) smallest = number;
                number = s.nextInt();
            }
            System.out.println("largest number = " + largest);
            System.out.println("smallest number = " + smallest);
        }catch (InputMismatchException e){
            System.out.println("not valid input ,, Please enter a number!!");
        }
        s.nextLine();

        //Q18:StringIndexOutOfBoundsException,,
        System.out.println("Q18=============================");

        try {
            System.out.println("enter a word");
            String wordd = s.nextLine();
            System.out.println("enter the letter");
            String letter = s.nextLine();
            int count = 0;
            for (int i = 0; i < wordd.length(); i++) {
                if (wordd.charAt(i) == letter.charAt(0))
                    count++;
            }
            System.out.println("Number of " + letter + "'s : " + count);
        }catch (StringIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }




    }

    public static int div(int number1, int number2) throws ArithmeticException {
        if (number2 == 0)
            throw new ArithmeticException("can't divide by zero");
        return number1 / number2;
    }

    public static int mod(int number1, int number2) throws ArithmeticException {
        if (number2 == 0)
            throw new ArithmeticException("can't divide by zero");
        return number1 % number2;
    }

    public static void checkSum(int n1, int n2, int n3) {
        int summ = n1 + n2;
        if (summ == n3) System.out.println("True");
        else throw new ArithmeticException("Numbers are not equal");

    }

    public static void checkEven(int numberr) {
        try {
            if (numberr % 2 != 0) throw new Exception("number is odd");
            else System.out.println("number is  even");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    public static void checkNum(int int1, int int2) {
         if(int1 !=int2) {
        System.out.println(int1 + " != " + int2);
    }
        if(int1 >=int2) {
        System.out.println(int1 + " >= " + int2);
    } else if(int1 <=int2) {
        System.out.println(int1 + " <= " + int2);
    }
}

public static void numStat(int n0) {
    if (n0 == 0) {
        System.out.println("zero");
    } else if (n0 > 0) {
        System.out.println("number is positive");
    } else {
        System.out.println("number is negative");
    }
}
public static String Test(int test){
    if(test>0){
       return "positive";
    } else if (test<0 && test!=-1) {
        return "negative";
    }
    else {
        return "zero";
    }
}

}