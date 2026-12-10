# Java Placement Course

## Day 1 - Introduction to Java

Day 1 covers the introduction to Java: JVM, JRE, JDK, basic syntax, compilation and execution. Programs begin from Day 2.

## Day 2

### 1. Add Two Numbers
Concept: Variables, arithmetic operators, Scanner input.

    import java.util.Scanner;
    public class Add {
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = a + b;
            System.out.println(c);
        }
    }

Sample Input:
    5 7
Sample Output:
    12
Logic & Explanation: Reads two integers a and b, adds them into c, prints the sum.

### 2. Sum of Pairwise Sums
Concept: Variables, arithmetic.

    import java.util.*;
    public class pbm1 {
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            int d = a + b;
            int e = a + c;
            int f = b + c;
            System.out.println(d);
            System.out.println(e);
            System.out.println(f);
        }
    }

Sample Input:
    1 2 3
Sample Output:
    3
    4
    5
Logic & Explanation: Reads three ints, prints pairwise sums a+b, a+c, b+c.

### 3. DataTypes
Concept: Primitive data types (byte, short, int, long).

    import java.util.Scanner;
    public class DataTypes {
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            byte a= sc.nextByte();
            short b = sc.nextShort();
            int c = sc.nextInt();
            long d = sc.nextLong();
            System.out.println("Byte:"+a+" Short:"+b+" Integer:"+c+" Long:" +d);
        }
    }

Sample Input:
    10 20 30 40
Sample Output:
    Byte:10 Short:20 Integer:30 Long:40
Logic & Explanation: Reads byte, short, int, long values and prints them with labels.

### 4. Character to Integer
Concept: Type casting char to int (Unicode value).

    import java.util.*;
    public class charToInt {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            char a = sc.next().charAt(0);
            int b = a;
            System.out.println(b);
        }
    }

Sample Input:
    A
Sample Output:
    65
Logic & Explanation: Reads a char and implicitly converts to its ASCII/Unicode int value.

### 5. Integer to Character
Concept: Type casting int to char.

    import java.util.*;
    public class intToChar {
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
            char b = (char)a ;
            System.out.println(b);
        }
    }

Sample Input:
    65
Sample Output:
    A
Logic & Explanation: Reads int and casts to char, printing corresponding character.

### 6. Add Char to Int
Concept: char + int arithmetic.

    import java.util.Scanner;
    public class AddCharToInt {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter char:");
            char a = sc.next().charAt(0);
            System.out.print("Enter int:");
            int b = sc.nextInt();
            int c = a+b;
            System.out.println(c);
        }
    }

Sample Input:
    A 5
Sample Output:
    70
Logic & Explanation: Adds ASCII value of char to int.

### 7. Float/Double to Int
Concept: Type casting float/double to int (truncation).

    import java.util.*;
    public class floatDoubleToInt {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter float:");
            float a = sc.nextFloat();
            System.out.print("Enter double");
            double b = sc.nextDouble();
            int c = (int)a;
            int d = (int)b;
            System.out.println("Converted float to int:");
            System.out.print(c);
        }
    }

Sample Input:
    3.7 9.2
Sample Output:
    Converted float to int:
    3
Logic & Explanation: Casts float and double to int, truncating decimals (only float result printed).

### 8. Celsius to Fahrenheit
Concept: Arithmetic, type casting.

    import java.util.Scanner;
    public class CelsToFahren {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter Celsius");
            int c = sc.nextInt();
            float f = ((float)c*(9.0f/5.0f)) + 32;
            System.out.printf("Converted to Fahrenheit: %.3f",f);
        }
    }

Sample Input:
    0
Sample Output:
    Converted to Fahrenheit: 32.000
Logic & Explanation: Converts Celsius to Fahrenheit using F = C*9/5 + 32.

### 9. Fahrenheit to Celsius
Concept: Arithmetic.

    import java.util.Scanner;
    public class FahrenToCels {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter Fahrenheit:");
            float f = sc.nextFloat();
            float c = (5.0f/9.0f)*(f-32);
            System.out.printf("Converted to Celsius:%.3f", c);
        }
    }

Sample Input:
    32
Sample Output:
    Converted to Celsius:0.000
Logic & Explanation: Converts Fahrenheit to Celsius using C = (F-32)*5/9.

## Day 2 Tasks

### 1. Banking Transaction
Concept: Modulus operator.

    import java.util.Scanner;
    public class BankingTransaction {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int amount = sc.nextInt();
            int remaining = amount % 500;
            System.out.println(remaining);
        }
    }

Sample Input:
    1234
Sample Output:
    234
Logic & Explanation: Prints remainder of amount divided by 500.

### 2. Byte Overflow
Concept: Type casting, overflow.

    import java.util.Scanner;
    public class ByteOverflow {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
            int b = sc.nextInt();
            byte res = (byte) ((byte) a + (byte) b);
            System.out.println(res);
        }
    }

Sample Input:
    100 50
Sample Output:
    -106
Logic & Explanation: Casts ints to byte, adds, casts back; overflow wraps around.

### 3. Currency Conversion
Concept: Multiplication, formatted output.

    import java.util.Scanner;
    public class CurrencyConversion {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            double usd = sc.nextDouble();
            double inr = usd * 82.73;
            System.out.printf("%.4f%n", inr);
        }
    }

Sample Input:
    1
Sample Output:
    82.7300
Logic & Explanation: Converts USD to INR at rate 82.73.

### 4. Data Storage Conversion
Concept: Division, type casting.

    import java.util.Scanner;
    public class DataStorageConversion {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int bytes = sc.nextInt();
            double kb = (double) bytes / 1024.0;
            System.out.printf("%.2f%n", kb);
        }
    }

Sample Input:
    2048
Sample Output:
    2.00
Logic & Explanation: Converts bytes to KB (divide by 1024).

### 5. Employee Bonus
Concept: Ternary operator.

    import java.util.Scanner;
    public class EmployeeBonus {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int score = sc.nextInt();
            int exp = sc.nextInt();
            int bonus = (exp < 1) ? 0 : (score > 90 ? 10000 : 5000);
            System.out.println(bonus);
        }
    }

Sample Input:
    95 2
Sample Output:
    10000
Logic & Explanation: Bonus 0 if exp<1; else 10000 if score>90 else 5000.

### 6. Even or Odd
Concept: Bitwise AND.

    import java.util.Scanner;
    public class EvenOrOdd {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            if ((n & 1) == 0) {
                System.out.println("Even");
            } else {
                System.out.println("Odd");
            }
        }
    }

Sample Input:
    4
Sample Output:
    Even
Logic & Explanation: Checks least significant bit; 0 means even.

### 7. Expression Evaluation
Concept: Operator precedence, type casting.

    import java.util.Scanner;
    public class ExpressionEvaluation {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            double result = (double) (a + b) / c + (double) (a * b);
            System.out.printf("%.2f%n", result);
        }
    }

Sample Input:
    2 3 4
Sample Output:
    6.50
Logic & Explanation: Computes (a+b)/c + a*b as double.

### 8. Rectangle Area and Perimeter
Concept: Arithmetic.

    import java.util.Scanner;
    public class RectangleAreaAndPerimeter {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            double l = sc.nextDouble();
            double b = sc.nextDouble();
            System.out.println("Area: " + (l * b));
            System.out.println("Perimeter: " + (2 * (l + b)));
        }
    }

Sample Input:
    4 5
Sample Output:
    Area: 20.0
    Perimeter: 18.0
Logic & Explanation: Computes area = l*b and perimeter = 2(l+b).

### 9. Swap Numbers
Concept: XOR swap.

    import java.util.Scanner;
    public class SwapNumbers {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
            int b = sc.nextInt();
            a = a ^ b;
            b = a ^ b;
            a = a ^ b;
            System.out.println(a);
            System.out.println(b);
        }
    }

Sample Input:
    3 5
Sample Output:
    5
    3
Logic & Explanation: Swaps two ints using XOR without temp variable.

### 10. Unicode Character
Concept: char to int (Unicode).

    import java.util.Scanner;
    public class UnicodeCharacter {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            char ch = sc.next().charAt(0);
            int unicode = (int) ch;
            System.out.println(unicode);
        }
    }

Sample Input:
    A
Sample Output:
    65
Logic & Explanation: Prints Unicode value of input char.

## Day 3

### 1. End With Zero
Concept: Modulus, conditional.

    import java.util.Scanner;
    public class endWithZero {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter number:");
            int n= sc.nextInt();
            if (n%10==0){
                System.out.println(n+" Ending with zero");
            }
            else{
                System.out.println(n+" Not ending with zero");
            }
        }
    }

Sample Input:
    20
Sample Output:
    20 Ending with zero
Logic & Explanation: Checks if last digit is 0 via n%10.

### 2. End With Seven
Concept: Modulus, conditional.

    import java.util.Scanner;
    public class endWithSeven {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter number:");
            int n= sc.nextInt();
            if (n%10==7){
                System.out.println(n+" Ending with seven");
            }
            else{
                System.out.println(n+" Not ending with seven");
            }
        }
    }

Sample Input:
    17
Sample Output:
    17 Ending with seven
Logic & Explanation: Checks if last digit is 7.

### 3. Check 2 Digits
Concept: Range check.

    import java.util.Scanner;
    public class check2digits {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n= sc.nextInt();
            System.out.println((n<100 && n>= 10)?"Yes":"No");
        }
    }

Sample Input:
    45
Sample Output:
    Yes
Logic & Explanation: Checks if number is between 10 and 99 inclusive.

### 4. Eliminate Last 2 Digits
Concept: Integer division.

    import java.util.Scanner;
    public class elLast2digits {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n= sc.nextInt();
            n/=100;
            System.out.println(n);
        }
    }

Sample Input:
    1234
Sample Output:
    12
Logic & Explanation: Removes last two digits by dividing by 100.

### 5. Check 2nd Digit 7
Concept: Integer division, modulus.

    import java.util.Scanner;
    public class check2ndDigit7 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n= sc.nextInt();
            System.out.println(((n/=100)%10==7)?"Yes":"No");
        }
    }

Sample Input:
    712
Sample Output:
    No
Logic & Explanation: Removes last two digits then checks units (hundreds' tens) == 7.

### 6. Divisible by 5 and 3
Concept: Modulus, if-else.

    import java.util.Scanner;
    public class chkDivby5and3 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            if (n%3==0 && n%5==0){
                System.out.println("Divisible by both");
            }
            else if(n%3==0){
                System.out.println("Divisible by 3");
            }
            else if(n%5==0){
                System.out.println("Divisible by 5");
            }
        }
    }

Sample Input:
    15
Sample Output:
    Divisible by both
Logic & Explanation: Checks divisibility by 3 and 5.

### 7. Absolute Difference (if-else)
Concept: Conditional, subtraction.

    import java.util.Scanner;
    import java.util.*;
    public class absoluteval {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
            int b=sc.nextInt();
            if (a>b){
                System.out.println(a-b);
            }
            else{
                System.out.println(b-a);
            }
        }
    }

Sample Input:
    5 9
Sample Output:
    4
Logic & Explanation: Prints absolute difference using if-else.

### 8. Absolute Difference (negate)
Concept: Conditional, multiplication.

    import java.util.Scanner;
    import java.util.*;
    public class absoluteval2 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
            int b=sc.nextInt();
            int c= a-b;
            if (c<0){
                c*=(-1);
            }
            System.out.println(c);
        }
    }

Sample Input:
    5 9
Sample Output:
    4
Logic & Explanation: Computes a-b, negates if negative.

### 9. Absolute Difference (Math.abs)
Concept: Math.abs.

    import java.util.Scanner;
    import java.util.*;
    import java.math.*;
    public class absoluteval3 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
            int b=sc.nextInt();
            System.out.println(Math.abs(a-b));
        }
    }

Sample Input:
    5 9
Sample Output:
    4
Logic & Explanation: Uses Math.abs for absolute difference.

### 10. Largest of Three
Concept: if-else comparison.

    import java.util.Scanner;
    public class largestnumber {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            if (a>b && a>c){
                System.out.println("Largest no: "+a);
            }
            else if (b>c){
                System.out.println("Largest no: "+b);
            }
            else {
                System.out.println("Largest no: "+c);
            }
        }
    }

Sample Input:
    3 7 5
Sample Output:
    Largest no: 7
Logic & Explanation: Compares three numbers and prints largest.

### 11. Student Grade
Concept: if statements, range check.

    import java.util.Scanner;
    public class stugrade {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            if(n>=90 && n<=100){
                System.out.println("A+");
            }
            if(n>=80 && n<90){
                System.out.println("A");
            }
            if(n>=60 && n<80){
                System.out.println("B");
            }
            if(n>=40 && n<60){
                System.out.println("C");
            }
            if(n<40){
                System.out.println("D");
            }
        }
    }

Sample Input:
    85
Sample Output:
    A
Logic & Explanation: Prints grade based on marks range.

### 12. Multiples of 3
Concept: for loop.

    public class multiplesof3 {
        public static void main(String[] args) {
            for (int i=3;i<100;i+=3)
                System.out.println(i);
        }
    }

Sample Output:
    3
    6
    ...
    99
Logic & Explanation: Prints multiples of 3 from 3 to 99.

### 13. Odd Numbers
Concept: for loop.

    public class oddno {
        public static void main(String[] args) {
            for (int i=1;i<100;) {
                System.out.println(i);
                i+=2;
            }
        }
    }

Sample Output:
    1
    3
    ...
    99
Logic & Explanation: Prints odd numbers from 1 to 99.

### 14. Sum of Digits
Concept: while loop, modulus.

    import java.util.Scanner;
    public class sumOfDigits {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter number");
            int n= sc.nextInt();
            int sum = 0;
            while(n!=0){
                sum=sum + n%10;
                n/=10;
            }
            System.out.println("Sum of digits: "+sum);
        }
    }

Sample Input:
    123
Sample Output:
    Sum of digits: 6
Logic & Explanation: Extracts each digit via modulus and accumulates sum.
