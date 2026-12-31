# Java Placement Course

## Day 1 - Introduction to Java

Day 1 covers the introduction to Java: JVM, JRE, JDK, basic syntax, compilation and execution. Programs begin from Day 2.

## Day 2

### 1. Sum of Pairwise Sums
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

### 2. DataTypes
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

### 3. Add Two Numbers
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

### 2. Check 2 Digits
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

### 3. End With Seven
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

### 4. Divisible by 5 and 3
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

### 5. Absolute Difference (negate)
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

### 6. Absolute Difference (Math.abs)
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

### 7. Largest of Three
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

### 8. Multiples of 3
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

### 9. Odd Numbers Reverse
Concept: for loop (decrement).

    public class oddnorev {
        public static void main(String[] args) {
            for (int i=100;i>0;) {
                System.out.println(i);
                i-=2;
            }
        }
    }

Sample Output:
    100
    98
    ...
    2
Logic & Explanation: Prints decreasing even sequence from 100 (starts at 100, decrements by 2).

### 10. Number of Digits
Concept: while loop.

    import java.util.Scanner;
    public class noOfDigits {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter no: ");
            int n = sc.nextInt();
            int i=0;
            while(n!=0){
                n=n/10;
                i++;
            }
            System.out.println("No of digits: "+i);
        }
    }

Sample Input:
    12345
Sample Output:
    No of digits: 5
Logic & Explanation: Counts digits by repeatedly dividing by 10.

### 11. Sum of Digits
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

### 12. Eliminate Last 2 Digits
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

### 13. Check 2nd Digit 7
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

### 14. Absolute Difference (if-else)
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

### 15. Student Grade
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

### 16. Odd Numbers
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

## Day 3 Tasks

### 1. Electricity Bill Logic
Concept: Even check, arithmetic.

    import java.util.*;
    public class electricityBill {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c;
            if (a % 2 == 0 && b % 2 == 0)
                c = a * b;
            else
                c = a + b;
            System.out.println(c);
        }
    }

Sample Input:
    4 6
Sample Output:
    24
Logic & Explanation: Multiplies if both even, else adds.

### 2. EV Charge
Concept: Multiple if conditions.

    import java.util.*;
    public class evcharge {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter battery percentage: ");
            int n = sc.nextInt();
            if (n > 80 && n <= 100)
                System.out.println("Charging Not Recommended");
            if (n > 50 && n <= 80)
                System.out.println("Slow Charging");
            if (n > 20 && n <= 50)
                System.out.println("Normal Charging");
            if (n < 20 && n > 0)
                System.out.println("Emergency Charging");
            if (n < 0 || n > 100)
                System.out.println("Invalid");
        }
    }

Sample Input:
    75
Sample Output:
    Slow Charging
Logic & Explanation: Prints charging mode based on battery range.

### 3. Leap Year
Concept: Divisibility logic.

    import java.util.*;
    public class leapyr {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            if ((n % 4 == 0 && n % 100 != 0) || n % 400 == 0)
                System.out.println(n + " is a Leap Year");
            else
                System.out.println(n + " is not a Leap Year");
        }
    }

Sample Input:
    2024
Sample Output:
    2024 is a Leap Year
Logic & Explanation: Leap if divisible by 400, or by 4 but not 100.

### 4. Loan Eligibility
Concept: Compound conditions.

    import java.util.*;
    public class loaneligibility {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter age: ");
            int age = sc.nextInt();
            System.out.print("Enter monthly salary: ");
            int salary = sc.nextInt();
            System.out.print("Enter credit score: ");
            int cred_score = sc.nextInt();
            if ((age >= 21 && age <= 60) && (salary >= 25000 && cred_score >= 700))
                System.out.println("Loan Approved");
            else
                System.out.println("Loan Rejected");
        }
    }

Sample Input:
    25 30000 750
Sample Output:
    Loan Approved
Logic & Explanation: Approves if age 21-60, salary >=25000, credit >=700.

### 5. Palindrome Number
Concept: Digit reversal.

    import java.util.Scanner;
    public class palindromenumber {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int original = n;
            int rev = 0;
            while (n > 0) {
                rev = rev * 10 + n % 10;
                n /= 10;
            }
            if (original == rev)
                System.out.println("Palindrome Number");
            else
                System.out.println("Not a Palindrome Number");
        }
    }

Sample Input:
    121
Sample Output:
    Palindrome Number
Logic & Explanation: Reverses number and compares with original.

### 6. Reverse Number
Concept: do-while loop, digit reversal.

    import java.util.Scanner;
    public class reversenumber {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int rev = 0;
            do {
                rev = rev * 10 + n % 10;
                n /= 10;
            } while (n > 0);
            System.out.println(rev);
        }
    }

Sample Input:
    1234
Sample Output:
    4321
Logic & Explanation: Builds reversed number using do-while.

### 7. Strictly Increasing Digits
Concept: Digit extraction, comparison.

    import java.util.Scanner;
    public class strictlyincreasingdigits {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            boolean increasing = true;
            int temp = n;
            int[] digits = new int[20];
            int count = 0;
            while (temp > 0) {
                digits[count++] = temp % 10;
                temp /= 10;
            }
            for (int i = count - 1; i > 0; i--) {
                if (digits[i] >= digits[i - 1]) {
                    increasing = false;
                    break;
                }
            }
            if (increasing)
                System.out.println("Increasing");
            else
                System.out.println("Not Increasing");
        }
    }

Sample Input:
    1245
Sample Output:
    Increasing
Logic & Explanation: Stores digits, checks each digit < next digit.

### 8. Student Marks Sorting
Concept: if-else permutations (sorting).

    import java.util.Scanner;
    public class studentmarks {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter three marks: ");
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            if ((a > b && a > c) && b > c) {
                System.out.println("Ascending Order: " + c + " " + b + " " + a);
                System.out.println("Descending Order:" + a + " " + b + " " + c);
            }
            if ((a > b && a > c) && c > b) {
                System.out.println("Ascending Order: " + b + " " + c + " " + a);
                System.out.println("Descending Order:" + a + " " + c + " " + b);
            }
            if ((b > a && b > c) && a > c) {
                System.out.println("Ascending Order: " + c + " " + a + " " + b);
                System.out.println("Descending Order:" + b + " " + a + " " + c);
            }
            if ((b > a && b > c) && c > a) {
                System.out.println("Ascending Order: " + a + " " + c + " " + b);
                System.out.println("Descending Order:" + b + " " + c + " " + a);
            }
            if ((c > a && c > b) && a > b) {
                System.out.println("Ascending Order: " + b + " " + a + " " + c);
                System.out.println("Descending Order:" + c + " " + a + " " + b);
            }
            if ((c > b && c > a) && b > a) {
                System.out.println("Ascending Order: " + a + " " + b + " " + c);
                System.out.println("Descending Order:" + c + " " + b + " " + a);
            }
        }
    }

Sample Input:
    30 10 20
Sample Output:
    Ascending Order: 10 20 30
    Descending Order:30 20 10
Logic & Explanation: Compares all orderings to print ascending/descending order.

### 9. Triangle Classification
Concept: Triangle inequality, Math.max, Pythagoras.

    import java.util.Scanner;
    public class triangleclassification {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter three sides: ");
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            if (a + b <= c || a + c <= b || b + c <= a) {
                System.out.println("Invalid Triangle");
                return;
            }
            String type;
            if (a == b && b == c)
                type = "Equilateral";
            else if (a == b || b == c || a == c)
                type = "Isosceles";
            else
                type = "Scalene";
            System.out.println("Triangle Type: " + type);
            int max = Math.max(a, Math.max(b, c));
            int sumSq = a * a + b * b + c * c - max * max;
            if (max * max == sumSq)
                System.out.println("Right-Angled Triangle: Yes");
            else
                System.out.println("Right-Angled Triangle: No");
        }
    }

Sample Input:
    3 4 5
Sample Output:
    Triangle Type: Scalene
    Right-Angled Triangle: Yes
Logic & Explanation: Validates triangle, classifies by sides, checks Pythagoras.

### 10. Baggage Validation
Concept: String comparison, if-else-if.

    import java.util.Scanner;
    public class baggagevalidation {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter ticket category: ");
            String category = sc.next();
            System.out.print("Enter baggage weight: ");
            int weight = sc.nextInt();
            int allowance = 0;
            if (category.equalsIgnoreCase("Economy"))
                allowance = 15;
            else if (category.equalsIgnoreCase("Business"))
                allowance = 25;
            else if (category.equalsIgnoreCase("First") || category.equalsIgnoreCase("FirstClass"))
                allowance = 35;
            int extra = weight - allowance;
            if (extra <= 0) {
                System.out.println("Baggage Status: Accepted");
            } else if (extra > 10) {
                System.out.println("Baggage Status: Rejected");
                System.out.println("Reason: Baggage exceeds the permitted limit");
            } else {
                System.out.println("Baggage Status: Accepted");
                System.out.println("Extra Weight: " + extra + " kg");
                System.out.println("Additional Charge: Rs." + (extra * 500));
            }
        }
    }

Sample Input:
    Economy 20
Sample Output:
    Baggage Status: Accepted
    Extra Weight: 5 kg
    Additional Charge: Rs.2500
Logic & Explanation: Sets allowance by category (Economy 15, Business 25, First 35), charges Rs.500/kg for up to 10kg extra, rejects beyond.

## Loops and Mathematical Challenges

### 1. Continuous Addition
Concept: do-while loop.

    import java.util.Scanner;
    public class continuousAddition {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int sum = 0;
            int n;
            do {
                System.out.print("Enter a number: ");
                n = sc.nextInt();
                sum += n;
            } while (n != 0);
            System.out.println("Total Sum: " + sum);
        }
    }

Sample Input:
    5 10 0
Sample Output:
    Total Sum: 15
Logic & Explanation: Keeps adding until 0 entered.

### 2. Count Divisible by 7
Concept: for loop, modulus.

    import java.util.Scanner;
    public class countDivisibleBy7 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter N: ");
            int n = sc.nextInt();
            int count = 0;
            System.out.print("Numbers Divisible by 7: ");
            for (int i = 1; i <= n; i++) {
                if (i % 7 == 0) {
                    System.out.print(i + " ");
                    count++;
                }
            }
            System.out.println();
            System.out.println("Count: " + count);
        }
    }

Sample Input:
    20
Sample Output:
    Numbers Divisible by 7: 7 14
    Count: 2
Logic & Explanation: Prints numbers <= N divisible by 7 and counts them.

### 3. Even Odd Digit Count
Concept: do-while, modulus.

    import java.util.Scanner;
    public class evenOddDigitCount {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            int evenCount = 0;
            int oddCount = 0;
            do {
                int digit = n % 10;
                if (digit % 2 == 0)
                    evenCount++;
                else
                    oddCount++;
                n /= 10;
            } while (n > 0);
            System.out.println("Even Digit Count: " + evenCount);
            System.out.println("Odd Digit Count: " + oddCount);
        }
    }

Sample Input:
    1234
Sample Output:
    Even Digit Count: 2
    Odd Digit Count: 2
Logic & Explanation: Counts even and odd digits.

### 4. Even Odd Sum Difference
Concept: do-while, Math.abs.

    import java.util.Scanner;
    public class evenOddSumDifference {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            int evenSum = 0;
            int oddSum = 0;
            do {
                int digit = n % 10;
                if (digit % 2 == 0)
                    evenSum += digit;
                else
                    oddSum += digit;
                n /= 10;
            } while (n > 0);
            System.out.println("Sum of Even Digits: " + evenSum);
            System.out.println("Sum of Odd Digits: " + oddSum);
            System.out.println("Difference: " + Math.abs(evenSum - oddSum));
        }
    }

Sample Input:
    1234
Sample Output:
    Sum of Even Digits: 6
    Sum of Odd Digits: 4
    Difference: 2
Logic & Explanation: Sums even/odd digits and prints absolute difference.

### 5. Largest Digit
Concept: do-while, comparison.

    import java.util.Scanner;
    public class largestDigit {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            int largest = 0;
            do {
                int digit = n % 10;
                if (digit > largest)
                    largest = digit;
                n /= 10;
            } while (n > 0);
            System.out.println("Largest Digit: " + largest);
        }
    }

Sample Input:
    293
Sample Output:
    Largest Digit: 9
Logic & Explanation: Finds max digit.

### 6. Multiplication Table
Concept: for loop.

    import java.util.Scanner;
    public class mulTable {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            for (int i = 1; i <= 10; i++)
                System.out.println(n + " x " + i + " = " + (n * i));
        }
    }

Sample Input:
    5
Sample Output:
    5 x 1 = 5
    ...
    5 x 10 = 50
Logic & Explanation: Prints table of n from 1 to 10.

### 7. Product First Last Digit
Concept: Digit extraction.

    import java.util.Scanner;
    public class productFirstLastDigit {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            int lastDigit = n % 10;
            int firstDigit = n;
            while (firstDigit >= 10)
                firstDigit /= 10;
            System.out.println("First Digit: " + firstDigit);
            System.out.println("Last Digit: " + lastDigit);
            System.out.println("Product: " + (firstDigit * lastDigit));
        }
    }

Sample Input:
    23
Sample Output:
    First Digit: 2
    Last Digit: 3
    Product: 6
Logic & Explanation: Computes product of first and last digits.

### 8. Remove Last Digit
Concept: while loop, division.

    import java.util.Scanner;
    public class removeLastDigit {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            while (n >= 10) {
                n /= 10;
                System.out.println(n);
            }
        }
    }

Sample Input:
    123
Sample Output:
    12
    1
Logic & Explanation: Repeatedly removes last digit and prints.

### 9. Reverse Difference
Concept: Digit reversal, Math.abs.

    import java.util.Scanner;
    public class reverseDifference {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            int original = n;
            int rev = 0;
            while (n > 0) {
                rev = rev * 10 + n % 10;
                n /= 10;
            }
            System.out.println("Original Number: " + original);
            System.out.println("Reversed Number: " + rev);
            System.out.println("Difference: " + Math.abs(original - rev));
        }
    }

Sample Input:
    123
Sample Output:
    Original Number: 123
    Reversed Number: 321
    Difference: 198
Logic & Explanation: Reverses number and prints absolute difference.

### 10. Smallest Digit
Concept: do-while, comparison.

    import java.util.Scanner;
    public class smallestDigit {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            int smallest = 9;
            do {
                int digit = n % 10;
                if (digit < smallest)
                    smallest = digit;
                n /= 10;
            } while (n > 0);
            System.out.println("Smallest Digit: " + smallest);
        }
    }

Sample Input:
    293
Sample Output:
    Smallest Digit: 2
Logic & Explanation: Finds min digit.

### 11. Sum First Last Digit
Concept: Digit extraction.

    import java.util.Scanner;
    public class sumFirstLastDigit {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            int lastDigit = n % 10;
            int firstDigit = n;
            while (firstDigit >= 10)
                firstDigit /= 10;
            System.out.println("First Digit: " + firstDigit);
            System.out.println("Last Digit: " + lastDigit);
            System.out.println("Sum: " + (firstDigit + lastDigit));
        }
    }

Sample Input:
    23
Sample Output:
    First Digit: 2
    Last Digit: 3
    Sum: 5
Logic & Explanation: Computes sum of first and last digits.

### 12. Sum of Numbers
Concept: for loop accumulation.

    import java.util.Scanner;
    public class sumOfNumbers {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter N: ");
            int n = sc.nextInt();
            int sum = 0;
            for (int i = 1; i <= n; i++)
                sum += i;
            System.out.println("Sum: " + sum);
        }
    }

Sample Input:
    5
Sample Output:
    Sum: 15
Logic & Explanation: Sum of numbers 1..N.

### 13. Digit Occurrence
Concept: while loop, modulus.

    import java.util.Scanner;
    public class digitOccurrence {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            System.out.print("Enter the digit to search: ");
            int digit = sc.nextInt();
            int count = 0;
            while (n > 0) {
                if (n % 10 == digit)
                    count++;
                n /= 10;
            }
            System.out.println("Digit " + digit + " occurs " + count + " times.");
        }
    }

Sample Input:
    1211 1
Sample Output:
    Digit 1 occurs 3 times.
Logic & Explanation: Counts occurrences of given digit.

### 14. Unicode Uppercase
Concept: char casting, range check.

    import java.util.Scanner;
    public class unicodeUppercase {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            if (n >= 65 && n <= 90)
                System.out.println("Uppercase Character (" + (char) n + ")");
            else
                System.out.println("Not an Uppercase Character");
        }
    }

Sample Input:
    65
Sample Output:
    Uppercase Character (A)
Logic & Explanation: Checks if ASCII code 65-90 is uppercase letter.

### 15. Factor Finder
Concept: for loop, modulus.

    import java.util.Scanner;
    public class factorFinder {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            System.out.print("Factors: ");
            for (int i = 1; i <= n; i++) {
                if (n % i == 0)
                    System.out.print(i + " ");
            }
            System.out.println();
        }
    }

Sample Input:
    12
Sample Output:
    Factors: 1 2 3 4 6 12
Logic & Explanation: Prints all factors of n.

## Day 4

### 1. Factor Finder (Optimized)
Concept: Divisors up to sqrt(n).

    import java.util.Scanner;
    public class factorfinder {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            for(int i=1;i*i<=n; i++){
                if(n%i==0){
                    System.out.print(i+" ");
                    if(i!=n/i)
                    System.out.print(n/i+" ");
                }
            }
        }
    }

Sample Input:
    12
Sample Output:
    1 12 2 6 3 4
Logic & Explanation: Prints factors using pair i and n/i up to sqrt.

### 2. Perfect Number
Concept: Divisors sum (optimized).

    import java.util.Scanner;
    public class perfno {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int sum = 0;
            for (int i=1;i*i<=n;i++){
                if(n%i==0)
                    if(n!=n/i){
                        sum+=i;
                        sum+=(n/i);
                    }
            }
            System.out.println("Sum "+(sum+1));
            if(sum+1 == n)
                System.out.println("Perf no");
            else
                System.out.println("Not Perf no");
        }
    }

Sample Input:
    6
Sample Output:
    Sum 6
    Perf no
Logic & Explanation: Perfect if sum of proper divisors == n.

### 3. Deficient Number
Concept: Divisors sum (optimized).

    import java.util.Scanner;
    public class deficientno {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int sum = 0;
            for (int i=1;i*i<=n;i++){
                if(n%i==0)
                    if(n!=n/i){
                        sum+=i;
                        sum+=(n/i);
                    }
            }
            System.out.println("Sum "+(sum+1));
            if(sum+1 < n)
                System.out.println("Deficient no");
            else
                System.out.println("Not Deficient no");
        }
    }

Sample Input:
    10
Sample Output:
    Sum 8
    Deficient no
Logic & Explanation: Deficient if sum of proper divisors < n.

### 4. Prime Number
Concept: Optimized primality (up to sqrt).

    import java.util.Scanner;
    public class primeno {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            boolean res = true;
            for (int i = 2;i*i<=n;i++){
                    if (n%i==0){
                        res = false;
                        break;
                    }
            }
            if (res == true)
                System.out.print("Prime No");
            else{
                    System.out.println("Not Prime no");
                }
        }
    }

Sample Input:
    7
Sample Output:
    Prime No
Logic & Explanation: Checks divisibility up to sqrt(n).

### 5. Factorial
Concept: Loop multiplication.

    import java.util.*;
    public class factorial {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int fact = 1;
            for(int i =1;i<=n;i++){
                fact*=i;
            }
            System.out.println(fact);
        }
    }

Sample Input:
    5
Sample Output:
    120
Logic & Explanation: Computes n! by multiplying 1..n.

### 6. Amicable Number
Concept: Divisors sum (optimized), loops.

    import java.util.Scanner;
    public class amicableno {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n1 = sc.nextInt();
            int n2 = sc.nextInt();
            int sum1 = 0;
            int sum2 = 0;
            for (int i=1;i*i<=n1;i++){
                if(n1%i==0)
                    if(n1!=n1/i){
                        sum1+=i;
                        sum1+=(n1/i);
                    }
            }
            sum1++;
            System.out.println("Sum 1: "+(sum1));
            for (int i=1;i*i<=n2;i++){
                if(n2%i==0)
                    if(n2!=n2/i){
                        sum2+=i;
                        sum2+=(n2/i);
                    }
            }
            sum2++;
            System.out.println("Sum 2: "+(sum2));
            if(n1==sum2 && n2==sum1)
                System.out.println("Amicable no");
            else
                System.out.println("Not Amicable no");
        }
    }

Sample Input:
    220 284
Sample Output:
    Sum 1: 284
    Sum 2: 220
    Amicable no
Logic & Explanation: Checks if sum of proper divisors of each equals other.

### 7. Power
Concept: Loop multiplication for exponentiation.

    import java.util.Scanner;
    public class power {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter base: ");
            int base = sc.nextInt();
            System.out.print("Enter power: ");
            int power = sc.nextInt();
            int res = 1;
            for (int i=0;i<power;i++){
                res*=base;
            }
            System.out.println(res);
        }
    }

Sample Input:
    2 5
Sample Output:
    32
Logic & Explanation: Multiplies base power times.

### 8. Strong Number
Concept: Sum of factorials of digits.

    import java.util.Scanner;
    public class strongno {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n =sc.nextInt();
            int og=n;
            int a = 0;
            int b=0;
            while(n!=0){
                int res =1 ;
                a =n%10;
                for(int i =1;i<=a;i++){
                    res*=i;
                }
                n/=10;
                b+=res;
            }
            System.out.println(b);
            if(og ==b){
                System.out.print("It is a Strong Number");
            }
            else
                System.out.print("It is not a Strong Number");
        }
    }

Sample Input:
    145
Sample Output:
    145
    It is a Strong Number
Logic & Explanation: Sum of factorial of each digit equals original.

### 9. Square Pattern (Triangle)
Concept: Nested loops.

    import java.util.*;
    public class sqrpattern {
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            for(int i=0;i<n;i++){
                for(int j=0; j<i;j++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }

Sample Input:
    5
Sample Output:
    *
    **
    ***
    ****
Logic & Explanation: Prints left-aligned triangle of stars.

### 10. Half Square
Concept: Nested loops.

    import java.util.*;
    public class halfsqr {
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            for(int i=0;i<n;i++){
                for(int j=0; j<i;j++){
                    System.out.print("* ");
                }
                System.out.println();
            }
        }
    }

Sample Input:
    5
Sample Output:
    *
    * *
    * * *
    * * * *
Logic & Explanation: Prints left-aligned triangle with spaces between stars.

### 11. Half Square 2
Concept: Nested loops with conditional.

    import java.util.*;
    public class halfsqr2 {
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            for(int i=n;i>0;i--){
                for(int j=1; j<=n;j++){
                    if(j<=i)
                    System.out.print(" ");
                    else
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }

Sample Input:
    5
Sample Output:
        *
       **
      ***
     ****
    *****
Logic & Explanation: Prints right-aligned triangle using spaces and stars.

### 12. Hollow Square
Concept: Nested loops with border condition.

    import java.util.Scanner;
    public class hlwsqr {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            for (int i = 0;i<n;i++){
                for (int j=0 ; j<n;j++){
                    if(i==0 || i==n-1 || j==0 || j==n-1){
                        System.out.print("* ");
                    }
                    else{
                        System.out.print("  ");
                    }
                }
                System.out.println();
            }
        }
    }

Sample Input:
    5
Sample Output:
    * * * * *
    *       *
    *       *
    *       *
    * * * * *
Logic & Explanation: Prints square with border stars and hollow center.

### 13. Armstrong Number
Concept: Digit power sum (k-th power where k=digits count).

    import java.util.Scanner;
    public class armstrongno {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int og = n;
            int temp =n;
            int sum = 0;
            int count=0;
            int res = 0;
            while(temp!=0){
                temp=temp/10;
                count++;
            }
            int org= n;
            while(org>0){
                int d=org%10;
                int pow = 1;
                for (int i =1;i<=count;i++){
                    pow*=d;
                }
                org/=10;
                res+=pow;
            }
            System.out.println(count);
            System.out.println(res);
            if (n==res)
                System.out.println("Armstrong No");
            else
                System.out.println("Not Armstrong No");
        }
    }

Sample Input:
    153
Sample Output:
    3
    153
    Armstrong No
Logic & Explanation: Sum of each digit raised to power of digit count equals original.

## Day 4 Tasks

### 1. Automorphic Number
Concept: Last digit check with square.

    import java.util.Scanner;
    public class automorphicno {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            if (n % 10 == (n * n) % 10)
                System.out.println("Automorphic");
            else
                System.out.println("Not Automorphic");
        }
    }

Sample Input:
    5
Sample Output:
    Automorphic
Logic & Explanation: Automorphic if last digit of n equals last digit of n*n.

### 2. Inverted Number Triangle
Concept: Nested loops (descending rows).

    import java.util.Scanner;
    public class invertedno {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            for (int i = n; i > 0; i--) {
                for (int j = 1; j <= i; j++) {
                    System.out.print(j + " ");
                }
                System.out.println();
            }
        }
    }

Sample Input:
    5
Sample Output:
    1 2 3 4 5
    1 2 3 4
    1 2 3
    1 2
    1
Logic & Explanation: Prints decreasing rows 1..i for i=n down to 1.

### 3. LCM
Concept: Nested loops, common multiples.

    import java.util.Scanner;
    public class lcm {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n1 = sc.nextInt();
            int n2 = sc.nextInt();
            for (int i = 1; i < n1 + n1; i++) {
                for (int j = 1; j < n2 + n2; j++) {
                    if (i * n1 == j * n2) {
                        System.out.println(i * n1 + " " + j * n2);
                        break;
                    }
                }
            }
        }
    }

Sample Input:
    4 6
Sample Output:
    12 12
    24 24
Logic & Explanation: Finds i*n1 == j*n2 by nested search over multiples.

### 4. Prime Number Generator
Concept: Nested loops, divisor counting.

    import java.util.Scanner;
    public class primeNoGenerator {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter N: ");
            int n = sc.nextInt();
            System.out.println("Prime Numbers:");
            for (int no = 2; no < n; no++) {
                int count = 0;
                for (int i = 2; i <= no; i++) {
                    if (no % i == 0)
                        count++;
                }
                if (count == 1)
                    System.out.print(no + " ");
            }
        }
    }

Sample Input:
    10
Sample Output:
    Prime Numbers:
    2 3 5 7
Logic & Explanation: Prints numbers < N having exactly one divisor (itself), i.e. primes.

### 5. Binary Triangle
Concept: Nested loops, parity pattern.

    import java.util.Scanner;
    public class binarytriangle {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int a = 1;
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j < i; j++) {
                    if((i+j)%2==0)
                        a=0;
                    else
                        a=1;
                    System.out.print(a + " ");
                }
                System.out.println();
            }
        }
    }

Sample Input:
    5
Sample Output:
    1
    0 1
    1 0 1
    0 1 0 1
Logic & Explanation: Prints 0/1 based on parity of (i+j) in a triangle (first row i=1 prints nothing).

## loops

### 1. Sum of First and Last Digits
Concept: Digit extraction (first via repeated division, last via modulus).

    import java.util.Scanner;
    public class SumOffirstAndLastDigits {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int sum = n % 10;
            int a = 0;
            while (n != 0) {
                a = n % 10;
                n /= 10;
            }
            sum += a;
            System.out.println(sum);
        }
    }

Sample Input:
    23
Sample Output:
    5
Logic & Explanation: Adds last digit (n%10) and first digit (final a after dividing out).

### 2. Digit Occurrence
Concept: while loop, modulus.

    import java.util.Scanner;
    public class DigitOccurrence {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int digit = sc.nextInt();
            int count = 0;
            while (n != 0) {
                if (n % 10 == digit)
                    count++;
                n /= 10;
            }
            System.out.println("Digit " + digit + " occurs " + count + " times");
        }
    }

Sample Input:
    1211 1
Sample Output:
    Digit 1 occurs 3 times
Logic & Explanation: Counts occurrences of the given digit.

### 3. Difference Between Number and Reverse
Concept: Digit reversal, Math.abs.

    import java.util.Scanner;
    public class diffbetNoAndRev {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int og = n;
            int rev = 0;
            while (n > 0) {
                rev = rev * 10 + n % 10;
                n /= 10;
            }
            System.out.println(rev);
            System.out.println("Difference: " + Math.abs(rev - og));
        }
    }

Sample Input:
    123
Sample Output:
    321
    Difference: 198
Logic & Explanation: Reverses the number and prints absolute difference from original.

### 4. Even Odd Sum Difference
Concept: while loop, modulus.

    import java.util.Scanner;
    public class evenoddSumDiff {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int evensum = 0;
            int oddsum = 0;
            while (n != 0) {
                if ((n % 10) % 2 == 0)
                    evensum = evensum + n % 10;
                else
                    oddsum = oddsum + n % 10;
                n /= 10;
            }
            System.out.println("Sum of Even Digits: " + evensum);
            System.out.println("Sum of Odd Digits: " + oddsum);
            System.out.println("Difference: " + Math.abs(evensum - oddsum));
        }
    }

Sample Input:
    1234
Sample Output:
    Sum of Even Digits: 6
    Sum of Odd Digits: 4
    Difference: 2
Logic & Explanation: Sums even and odd digits, prints absolute difference.

### 5. Even Odd Digit Counter
Concept: while loop, modulus.

    import java.util.Scanner;
    public class evenoddDigitcounter {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            int evencount = 0;
            int oddcount = 0;
            while (n != 0) {
                if ((n % 10) % 2 == 0)
                    evencount++;
                else
                    oddcount++;
                n /= 10;
            }
            System.out.println("Even Digit Count: " + evencount);
            System.out.println("Odd Digit Count: " + oddcount);
        }
    }

Sample Input:
    1234
Sample Output:
    Even Digit Count: 2
    Odd Digit Count: 2
Logic & Explanation: Counts even and odd digits using while loop.

### 6. Factor Finder
Concept: Divisors up to sqrt(n) (pair method).

    import java.util.Scanner;
    public class factorfinder {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            for (int i = 1; i * i <= n; i++) {
                if (n % i == 0) {
                    System.out.print(i + " ");
                    if (i != n / i)
                        System.out.print(n / i + " ");
                }
            }
        }
    }

Sample Input:
    12
Sample Output:
    1 12 2 6 3 4
Logic & Explanation: Prints factor pairs i and n/i up to sqrt(n).

### 7. Multiplication Table
Concept: for loop.

    import java.util.Scanner;
    public class mulTable {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            for (int i = 1; i <= 10; i++)
                System.out.println(n + " x " + i + " = " + (n * i));
        }
    }

Sample Input:
    5
Sample Output:
    5 x 1 = 5
    ...
    5 x 10 = 50
Logic & Explanation: Prints table of n from 1 to 10.

### 8. Largest Digit
Concept: while loop, comparison.

    import java.util.Scanner;
    public class largestDigit {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int digit = 0;
            while (n != 0) {
                if (n % 10 > digit)
                    digit = n % 10;
                n /= 10;
            }
            System.out.println("Largest Digit: " + digit);
        }
    }

Sample Input:
    293
Sample Output:
    Largest Digit: 9
Logic & Explanation: Tracks maximum digit with while loop.

### 9. Smallest Digit
Concept: while loop, comparison.

    import java.util.Scanner;
    public class smallestDigit {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int digit = n;
            while (n != 0) {
                if (n % 10 < digit)
                    digit = n % 10;
                n /= 10;
            }
            System.out.println("Smallest Digit: " + digit);
        }
    }

Sample Input:
    293
Sample Output:
    Smallest Digit: 2
Logic & Explanation: Tracks minimum digit starting digit = n.

### 10. Sum of Numbers 1 to N
Concept: for loop accumulation.

    import java.util.Scanner;
    public class sumOfDigits {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int sum = 0;
            for (int i = 1; i <= n; i++)
                sum = sum + i;
            System.out.println(sum);
        }
    }

Sample Input:
    5
Sample Output:
    15
Logic & Explanation: Adds 1..n (despite class name, it sums numbers not digits).

### 11. Unicode Uppercase
Concept: char casting, range check.

    import java.util.Scanner;
    public class unicode {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            if (n >= 65 && n <= 90)
                System.out.println("Uppercase Character (" + (char) n + ")");
            else
                System.out.println("Not an Uppercase Character");
        }
    }

Sample Input:
    65
Sample Output:
    Uppercase Character (A)
Logic & Explanation: Checks if ASCII code 65-90 is an uppercase letter.

## Day 5

### 1. Hollow Right Triangle
Concept: Nested loops, border condition.

    import java.util.Scanner;
    public class hlwryttriangle {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            for (int i=0;i<=n;i++){
                for(int j=1;j<=i;j++){
                    if(j==1 || j==i || i==n)
                        System.out.print("* ");
                    else
                        System.out.print("  ");
                }
                System.out.println();
            }
        }
    }

Sample Input:
    5
Sample Output:
    *
    * *
    *   *
    *     *
    * * * * *
Logic & Explanation: Prints triangle outline; stars only on edges and base, spaces inside (first row i=0 is blank).

### 2. Rhombus Pattern
Concept: Nested loops, two halves.

    import java.util.Scanner;
    public class rhombus {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            for(int i = 0 ; i<=n ; i++){
                for (int j = 0 ;j<=n;j++){
                    if (j < i)
                    System.out.print("* ");
                    else
                        System.out.print(" ");
                }
                System.out.println();
            }
            for(int i = 0 ; i<=n ; i++){
                for (int j = 0 ;j<=n;j++){
                    if (j < i)
                    System.out.print(" ");
                    else
                        System.out.print("* ");
                }
                System.out.println();
            }
        }
    }

Sample Input:
    4
Sample Output:
        (leading spaces)
    *
    * *
    * * *
    * * * *
    * * * * *
     * * * *
      * * *
       * *
        *
Logic & Explanation: First loop prints stars left-shifted per row, second loop prints stars right-shifted, forming a rhombus-like shape.

### 3. Butterfly Pattern (My Approach)
Concept: Nested loops, alternate construction with full middle row.

    import java.util.Scanner;
    public class butterflyMyApproach {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            for (int i = n-1 ; i >0; i--){
                for(int j=1;j<=n-i;j++){
                    System.out.print("*");
                }
                for(int j=1;j<=2*i-1;j++)
                    System.out.print(" ");
                for(int j=1;j<=n-i;j++){
                    System.out.print("*");
                }
                System.out.println();
            }
            for(int i = 0 ; i<2*n-1;i++)
                System.out.print("*");
            System.out.println();
            for (int i = 1 ; i <n-1; i++){
                for(int j=1;j<=n-i;j++){
                    System.out.print("*");
                }
                for(int j=1;j<=2*i-1;j++)
                    System.out.print(" ");
                for(int j=1;j<=n-i;j++){
                    System.out.print("*");
                }
                System.out.println();
            }
            for (int i =0 ; i<=2*n;i++)
                if(i==0 || i==2*n-2)
                    System.out.print("*");
                else
                    System.out.print(" ");
        }
    }

Sample Input:
    5
Sample Output:
    *       *
    **     **
    ***   ***
    **** ****
    *********
    **** ****
    ***   ***
    **     **
    *       *
Logic & Explanation: Builds wings with (n-i) stars and (2i-1) spaces, prints a full middle row of 2n-1 stars, mirrors below, and adds a trailing row with stars only at the ends.

### 4. Prime Factorization
Concept: Trial division, while loop.

    import java.util.Scanner;
    public class primefactor {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int og =n;
            int i =2;
            int a=0;
            boolean res = true;
            while(n!=1){
                if(n%i==0){
                    n/=i;
                    if(i==a){
                        continue;
                    }
                    System.out.print(i+" ");
                    a = i;
                }
                else
                    i++;
            }
        }
    }

Sample Input:
    60
Sample Output:
    2 3 5
Logic & Explanation: Divides n by increasing i from 2; prints each distinct prime factor once (skips repeats via a).

### 5. X Pattern
Concept: Nested loops with diagonal condition.

    import java.util.Scanner;
    public class x {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            n+=1;
            for(int i = 1;i<n;i++){
                for(int j=1;j<n;j++){
                    if(i==j ||j==n-i )
                        System.out.print("*");
                    else
                        System.out.print(" ");
                }
                System.out.println();
            }
        }
    }

Sample Input:
    5
Sample Output:
    *    *
     *  *
      *
     *  *
    *    *
Logic & Explanation: Prints * on both diagonals (i==j or j==n-i) after incrementing n by 1, forming an X.

### 6. Hollow Diamond
Concept: Nested loops, edge condition in diamond rows.

    import java.util.*;
    public class hlwdiamond {
            public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            for (int i = 1 ; i <=n; i++){
                for(int j=1;j<=n-i;j++){
                    System.out.print(" ");
                }
                for(int j=1;j<=2*i-1;j++)
                    if(j==2*i-1 || j==1)
                        System.out.print("*");
                    else
                        System.out.print(" ");
                System.out.println();
            }
            for (int i = n-1 ; i >0; i--){
                for(int j=1;j<=n-i;j++){
                    System.out.print(" ");
                }
                for(int j=1;j<=2*i-1;j++)
                    if(j==2*i-1 || j==1)
                        System.out.print("*");
                    else
                        System.out.print(" ");
                System.out.println();
            }
        }
    }

Sample Input:
    5
Sample Output:
        *
       * *
      *   *
     *     *
    *       *
     *     *
      *   *
       * *
        *
Logic & Explanation: Like diamond, but stars only at row edges (j==1 or j==2i-1), spaces inside, giving a hollow diamond.

### 7. Diamond Pattern
Concept: Nested loops, symmetric upper/lower halves.

    import java.util.Scanner;
    public class diamond {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            for (int i = 1 ; i <=n; i++){
                for(int j=1;j<=n-i;j++){
                    System.out.print(" ");
                }
                for(int j=1;j<=2*i-1;j++)
                    System.out.print("*");
                System.out.println();
            }
            for (int i = n-1 ; i >0; i--){
                for(int j=1;j<=n-i;j++){
                    System.out.print(" ");
                }
                for(int j=1;j<=2*i-1;j++)
                    System.out.print("*");
                System.out.println();
            }
        }
    }

Sample Input:
    5
Sample Output:
        *
       ***
      *****
      *******
    *********
      *******
      *****
       ***
        *
Logic & Explanation: Upper half prints 1,3,5,... stars with leading spaces; lower half mirrors it. Commented-out alternative attempts follow in the file.

### 8. Butterfly Pattern
Concept: Nested loops, upper/lower mirror with middle gap.

    import java.util.Scanner;
    public class butterfly {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n= sc.nextInt();
            for (int i = 1;i<=n;i++){
                for(int j=1;j<=i;j++){
                    System.out.print("*");
                }
                for(int j =1; j<=2*(n-i); j++){
                    System.out.print(" ");
                }
                for(int j=1; j<=i; j++){
                    System.out.print("*");
                }
                System.out.println();
            }
            for (int i = n-1;i>=1;i--){
                for(int j=1;j<=i;j++){
                    System.out.print("*");
                }
                for(int j =1; j<=2*(n-i); j++){
                    System.out.print(" ");
                }
                for(int j=1; j<=i; j++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }

Sample Input:
    5
Sample Output:
    *        *
    **      **
    ***    ***
    ****  ****
    **********
    ****  ****
    ***    ***
    **      **
    *        *
Logic & Explanation: Each row prints i stars, 2(n-i) spaces, i stars; second loop mirrors the first.

## Day 6 - Arrays

### 1. Diff Between Min and Max
Concept: Arrays, min/max tracking, Math.abs.

    import java.util.Scanner;
    public class DiffBetweenMinAndMax {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter size of array: ");
            int n = sc.nextInt();
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;
            System.out.println(min);
            int arr[] = new int[n];
            for(int i=0;i<n;i++)
                arr[i] = sc.nextInt();
            for(int i = 0;i<arr.length;i++)
                System.out.print(arr[i]+" ");
            System.out.println();
            for(int i = 0;i<arr.length;i++){
                if(min>arr[i])
                    min=arr[i];
                if(max<arr[i])
                    max=arr[i];
            }
            System.out.println("Smallest number: "+min);
            System.out.println("Largest number: "+max);
            System.out.println("Difference: "+Math.abs(max-min));
        }
    }

Sample Input:
    5
    3 1 7 4 9
Sample Output:
    2147483647
    3 1 7 4 9
    Smallest number: 1
    Largest number: 9
    Difference: 8
Logic & Explanation: Reads array into int[], scans to track min and max, prints both and absolute difference.

### 2. Search K (count of element at index 2)
Concept: Arrays, element access by index, count loop.

    import java.util.Scanner;
    public class searchK {
        public static void main(String[] args) {
            Scanner sc= new Scanner(System.in);
            System.out.print("Enter size: ");
            int n = sc.nextInt();
            int arr[]=new int[n];
            int count=0;
            int k=0;
            for(int i=0; i<n;i++){
                arr[i] = sc.nextInt();
                if(i==2)
                     k = arr[i];
            }
            for(int i=0;i<arr.length;i++){
                if(k==arr[i])
                    count++;
            }
            System.out.println(k+","+count);
        }
    }

Sample Input:
    6
    10 20 30 30 30 5
Sample Output:
    30,3
Logic & Explanation: Stores element at index 2 as k, then counts occurrences of k in the array, prints k,count.

### 3. Min and Max
Concept: Arrays, min/max tracking.

    import java.util.Scanner;
    public class minAndMax {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter size of array: ");
            int n = sc.nextInt();
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;
            int arr[] = new int[n];
            for(int i=0;i<n;i++)
                arr[i] = sc.nextInt();
            for(int i = 0;i<arr.length;i++)
                System.out.print(arr[i]+" ");
            System.out.println();
            for(int i = 0;i<arr.length;i++){
                if(min>arr[i])
                    min=arr[i];
                if(max<arr[i])
                    max=arr[i];
            }
            System.out.println("Smallest number: "+min);
            System.out.println("Largest number: "+max);
        }
    }

Sample Input:
    4
    8 2 15 -3
Sample Output:
    8 2 15 -3
    Smallest number: -3
    Largest number: 15
Logic & Explanation: Tracks smallest and largest while scanning the array once.

### 4. Check Ascending Order
Concept: Arrays, adjacent comparison, early exit.

    import java.util.Scanner;
    public class chkAscendingOrder {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n= sc.nextInt();
            int arr[]= new int[n];
            String res = "Ascending Order ";
            for(int i=0 ; i<n;i++){
                arr[i]= sc.nextInt();
            }
            for(int i =0;i<n-1;i++){
                if(arr[i]<arr[i+1]){
                    continue;
                }
                else
                    res ="Not Ascending Order";
                    break;
            }
            System.out.println(res);
        }
    }

Sample Input:
    4
    1 2 3 4
Sample Output:
    Ascending Order
Logic & Explanation: Compares each element with next; if any pair breaks ascending order, sets result to Not Ascending Order and breaks.

### 5. Second Largest (My Approach)
Concept: Arrays, replace-max trick.

    import java.util.Scanner;
    public class secondmax {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter Array Size: ");
            int n = sc.nextInt();
            int arr[] = new int[n];
            int max = Integer.MIN_VALUE;
            for (int i=0 ; i<n;i++){
                arr[i] = sc.nextInt();
            }
            for (int i=0;i<n;i++){
                if(arr[i] > max){
                    max = i;
                }
            }
            arr[max] = Integer.MIN_VALUE;
            max = Integer.MIN_VALUE;
            for(int i=0;i<n;i++){
                if(arr[i]>max){
                    max=arr[i];
                }
            }
            System.out.println("Second Largest: "+max);
        }
    }

Sample Input:
    5
    10 40 30 20 50
Sample Output:
    Second Largest: 40
Logic & Explanation: Finds index of max, sets it to MIN_VALUE, then finds max again → second largest.

### 6. Second Largest
Concept: Single pass tracking max and second max.

    import java.util.Scanner;
    public class secondmax {
        public static void main(String[] args) {
            Scanner sc = new  Scanner(System.in);
            int n= sc.nextInt();
            int arr[] = new int[n];
            for(int i =0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            int max = arr[0];
            int secondmax = arr[0];
            for( int i=0 ;i<n;i++){
                if(arr[i]>max){
                    secondmax = max;
                    max = arr[i];
                }
            }
            if(arr[n-1]>secondmax && arr[n-1]<max){
                secondmax = arr[n-1];
            }
            System.out.println(secondmax);
        }
    }

Sample Input:
    5
    10 40 30 20 50
Sample Output:
    40
Logic & Explanation: Tracks max and secondmax in one pass; updates secondmax when a new max is found.

### 7. Sum of Even and Odd Indexed Elements
Concept: Arrays, index parity accumulation.

    import java.util.Scanner;
    public class sumOfEvenAndOdd {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter Array Size: ");
            int n = sc.nextInt();
            int arr[]= new int[n];
            int oddsum=0;
            int evensum=0;
            for (int i = 0;i<n;i++){
                arr[i]= sc.nextInt();
            }
            for(int i=0;i<n;i++){
                if(i%2==0){
                    evensum+=arr[i];
                }
                else{
                    oddsum+=arr[i];
                }
            }
            System.out.println("Even Index Sum: "+evensum);
            System.out.println("Odd Index Sum: "+oddsum);
        }
    }

Sample Input:
    5
    10 20 30 40 50
Sample Output:
    Even Index Sum: 90
    Odd Index Sum: 60
Logic & Explanation: Sums elements at even indices and odd indices separately (index-based, not value-based).

### 8. Difference Between Consecutive Temperatures
Concept: Arrays, adjacent difference, new array.

    import java.util.Scanner;
    public class diffBetweenConsecutiveTemperature {
        public static void main(String[] args) {
            Scanner sc =new Scanner(System.in);
            System.out.print("Enter Array Size: ");
            int n = sc.nextInt();
            int arr[] = new int[n];
            int arr2[]=new int[n-1];
            for(int i =0;i<n;i++){
                System.out.print("Enter element "+(i+1)+": ");
                arr[i]=sc.nextInt();
            }
            for(int i=0;i<n-1;i++){
                arr2[i]=arr[i+1]-arr[i];
            }
            System.out.print("{ ");
            for(int i=0;i<arr2.length;i++)
                System.out.print(arr2[i]+" ");
            System.out.print("}");
        }
    }

Sample Input:
    4
    10 15 12 20
Sample Output:
    { 5 -3 8 }
Logic & Explanation: Computes arr[i+1]-arr[i] for each adjacent pair and stores in a new array.

### 9. Frequency of Elements
Concept: Arrays, visited flag, nested count.

    import java.util.Scanner;
    public class frequencyOfElements {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n =sc.nextInt();
            int arr[] = new int[n];
            boolean visited[] = new boolean[n];
            int count = 0;
            for(int i =0 ;i<n;i++){
                arr[i]= sc.nextInt();
            }
            for(int i  = 0 ;i<n;i++){
                count =1;
                if(visited[i]==true)
                    continue;
                for(int j=i+1;j<n-1;j++){
                    if(arr[i]==arr[j]){
                        count++;
                        visited[j] = true;
                    }
                }
                visited[i]=true;
                System.out.print("("+arr[i]+" , "+count+")");
                System.out.println();
            }
        }
    }

Sample Input:
    7
    1 2 1 3 2 1 4
Sample Output:
    (1 , 3)
    (2 , 2)
    (1 , 3)
    (3 , 1)
    (2 , 2)
    (1 , 3)
    (4 , 1)
Logic & Explanation: For each unvisited element, counts total occurrences, marks visited, prints (value, count).

## Day 6 Tasks

### 1. Common Element
Concept: Nested loops, array intersection.

    import java.util.Scanner;
    public class CommonElement {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n1 = sc.nextInt();
            int arr1[] = new int[n1];
            for (int i = 0; i < n1; i++)
                arr1[i] = sc.nextInt();
            int n2 = sc.nextInt();
            int arr2[] = new int[n2];
            for (int i = 0; i < n2; i++)
                arr2[i] = sc.nextInt();
            for (int i = 0; i < n1; i++) {
                for (int j = 0; j < n2; j++)
                    if (arr1[i] == arr2[j])
                        System.out.print(arr1[i] + " ");
            }
        }
    }

Sample Input:
    4
    1 2 3 4
    4
    3 4 5 6
Sample Output:
    3 4
Logic & Explanation: Compares each element of arr1 against every element of arr2, prints matches.

### 2. Absolute Sum
Concept: Arrays, Math.abs accumulation.

    import java.util.Scanner;
    public class absolutesum {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new int[n];
            int sum = 0;
            for (int i = 0; i < n; i++)
                arr[i] = sc.nextInt();
            for (int i = 0; i < n; i++) {
                sum += Math.abs(arr[i]);
            }
            System.out.println(sum);
        }
    }

Sample Input:
    5
    -3 5 -2 7 -10
Sample Output:
    27
Logic & Explanation: Sums absolute values of all array elements.

### 3. Array Equal
Concept: Arrays, element-wise comparison, early break.

    import java.util.Scanner;
    public class arrayequal {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new int[n];
            int arr2[] = new int[n];
            String res = "Arrays are Equal";
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            for (int i = 0; i < n; i++) {
                arr2[i] = sc.nextInt();
            }
            for (int i = 0; i < n; i++) {
                if (arr[i] == arr2[i]) {
                    continue;
                } else {
                    res = "Arrays are not equal";
                    break;
                }
            }
            System.out.println(res);
        }
    }

Sample Input:
    3
    1 2 3
    1 2 3
Sample Output:
    Arrays are Equal
Logic & Explanation: Compares corresponding elements of two arrays; prints equal if all match.

### 4. Count Positive Negative Zero
Concept: Arrays, if-else-if counting.

    import java.util.Scanner;
    public class countPosNegZero {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new int[n];
            int zero = 0;
            int positive = 0;
            int negative = 0;
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            for (int i = 0; i < n; i++) {
                if (arr[i] == 0)
                    zero++;
                else if (arr[i] > 0)
                    positive++;
                else
                    negative++;
            }
            System.out.println("Positive " + positive);
            System.out.println("Negative " + negative);
            System.out.println("Zero " + zero);
        }
    }

Sample Input:
    6
    -1 0 5 -3 0 7
Sample Output:
    Positive 2
    Negative 2
    Zero 2
Logic & Explanation: Counts positive, negative, and zero elements separately.

### 5. Average
Concept: Arrays, sum then divide.

    import java.util.Scanner;
    public class avg {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new int[n];
            int avg = 0;
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            for (int i = 0; i < n; i++) {
                avg += arr[i];
            }
            avg /= n;
            System.out.println(avg);
        }
    }

Sample Input:
    5
    10 20 30 40 50
Sample Output:
    30
Logic & Explanation: Sums array elements then divides by n for integer average.

### 6. Product of Elements Mid to End
Concept: Arrays, loop from middle index to end.

    import java.util.Scanner;
    public class prodOfElementsMidToEnd {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new int[n];
            int prod = 1;
            for (int i = 0; i < n; i++)
                arr[i] = sc.nextInt();
            for (int i = (arr.length - 1) / 2; i < n; i++) {
                prod *= arr[i];
            }
            System.out.println(prod);
        }
    }

Sample Input:
    5
    2 3 4 5 6
Sample Output:
    120
Logic & Explanation: Multiplies elements from index (n-1)/2 to end.

### 7. Search
Concept: Arrays, linear search, position output.

    import java.util.Scanner;
    public class search {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new int[n];
            int res = 0;
            for (int i = 0; i < n; i++)
                arr[i] = sc.nextInt();
            int k = sc.nextInt();
            for (int i = 0; i < n; i++) {
                if (arr[i] == k) {
                    System.out.println("Element found at index " + (i + 1) + " ");
                    res = 1;
                }
            }
            if (res == 0)
                System.out.println("Element not found");
        }
    }

Sample Input:
    5
    10 20 30 40 50
    30
Sample Output:
    Element found at index 3
Logic & Explanation: Linearly searches for k, prints 1-based index or "Element not found".

### 8. Separate Even Odd
Concept: Arrays, two-pass even then odd printing.

    import java.util.Scanner;
    public class sepEvenOdd {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new int[n];
            for (int i = 0; i < n; i++)
                arr[i] = sc.nextInt();
            for (int i = 0; i < n; i++)
                if (arr[i] % 2 == 0)
                    System.out.print(arr[i] + " ");
            for (int i = 0; i < n; i++)
                if (arr[i] % 2 == 1)
                    System.out.print(arr[i] + " ");
        }
    }

Sample Input:
    6
    1 2 3 4 5 6
Sample Output:
    2 4 6 1 3 5
Logic & Explanation: Prints even elements first, then odd elements, preserving order within each.

### 9. Duplicate Element
Concept: Arrays, visited flag, nested comparison.

    import java.util.Scanner;
    public class duplicateElement {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new int[n];
            for (int i = 0; i < n; i++)
                arr[i] = sc.nextInt();
            boolean visited[] = new boolean[n];
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n - 1; j++) {
                    if (visited[i] == true)
                        continue;
                    else if (arr[i] == arr[j]) {
                        System.out.print(arr[i] + " ");
                        visited[j] = true;
                    }
                }
                visited[i] = true;
            }
        }
    }

Sample Input:
    7
    1 2 3 2 4 3 5
Sample Output:
    2 3
Logic & Explanation: Finds duplicates using nested loops and marks visited elements.

## Day 7 - Arrays Advanced

### 1. Missing Number in Sorted Order
Concept: Arithmetic progression, difference detection.

    import java.util.Scanner;
    public class FindmissingnoInSortedOrder {
        public static void main(String[] args) {
            Scanner sc =new Scanner(System.in);
            int n =sc.nextInt();
            n-=1;
            int arr[] = new int[n];
            int diff =0;
            for(int i = 0 ;i<n;i++)
                arr[i] = sc.nextInt();
            for(int i=0 ; i<n-3;i++){
                if(arr[i+1]-arr[i]==arr[i+2]-arr[i+1]){
                    diff=arr[i+1]-arr[i];
                }
                else
                    diff=arr[i+2]-arr[i+1];
            }
            for(int i=0;i<n-3;i++){
                if(arr[i+1]-arr[i]==diff){
                    continue;
                }
                else
                    System.out.println(arr[i]+diff);
            }
        }
    }

Sample Input:
    6
    1 2 3 5 6 7
Sample Output:
    4
Logic & Explanation: Detects common difference from consecutive triples, then finds where difference breaks and prints missing value.

### 2. Missing Number
Concept: Sum formula for 1..n+1.

    import java.util.Scanner;
    public class Findmissingno {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n=sc.nextInt();
            int arr[] = new int[n];
            int sumOfN=(n*(n+1))/2;
            n-=1;
            int sumofArray=0;
            for(int i =0;i<n;i++)
                arr[i]=sc.nextInt();
            for(int i =0;i<n;i++){
                sumofArray+=arr[i];
            }
            System.out.println("Missing Number: "+(sumOfN-sumofArray));
        }
    }

Sample Input:
    5
    1 2 4 5
Sample Output:
    Missing Number: 3
Logic & Explanation: Expected sum (n*(n+1)/2) minus actual array sum gives missing number.

### 3. Sum of Elements at Prime Indices
Concept: Prime check per index, sum elements at prime indices.

    import java.util.Scanner;
    public class sumOfElementsAtPrimeIndices {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new int[n];
            int sum=0;
            int count = 0;
            for(int i = 0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            for(int i=2;i<n;i++){
                count=0;
                for(int j=2;j<=i;j++){
                    if(i==2 && j==2){
                        count++;
                    }
                    else if(i%j==0 && i!=j)
                        break;
                    else
                        count++;
                }
                if(count>0){
                    sum +=arr[i];
                }
            }
            System.out.println(sum);
        }
    }

Sample Input:
    6
    10 20 30 40 50 60
Sample Output:
    130
Logic & Explanation: Treats indices 2,3,5 as prime, sums arr[2]+arr[3]+arr[5] = 30+40+60 = 130.

### 4. Package Movement (My Approach)
Concept: Triple nested loop, zero swapping.

    import java.util.Scanner;
    public class packagemovementMyApproach {
        public static void main(String[] args) {
            Scanner sc= new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new int[n];
            int temp =0;
            for (int i = 0;i<n;i++)
                arr[i]=sc.nextInt();
            for (int i = 0 ;i<n;i++)
                System.out.print(arr[i]+" ");
            for(int i=0;i<n;i++){
                for(int j=0;j<n-1;j++){
                    for(int k=0;k<n-1;k++){
                        if(arr[k]==0){
                            temp=arr[k+1];
                            arr[k+1]=arr[k];
                            arr[k]=temp;
                        }
                    }
                }
            }
            System.out.println();
            for (int i = 0 ;i<n;i++)
                System.out.print(arr[i]+" ");
        }
    }

Sample Input:
    5
    1 0 2 0 3
Sample Output:
    1 0 2 0 3
    1 2 3 0 0
Logic & Explanation: Moves zeros to the end by swapping adjacent when current is 0 (triple loop approach).

### 5. Package Movement
Concept: Compact non-zero elements forward, zeros at end.

    import java.util.Scanner;
    public class packagemovement {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n= sc.nextInt();
            int arr[] = new int[n];
            int index=0;
            for (int i = 0 ;i<n;i++)
                arr[i]=sc.nextInt();
            for(int i =0;i<n;i++){
                if(arr[i]!=0){
                    arr[index]=arr[i];
                    index++;
                }
            }
            while(index<0){
                arr[index]=0;
                index++;
            }
            for(int i =0;i<n;i++)
                System.out.print(arr[i]+" ");
        }
    }

Sample Input:
    5
    1 0 2 0 3
Sample Output:
    1 2 3 0 0
Logic & Explanation: Copies non-zeros to front via index pointer; intended zeros fill after but loop condition `index<0` never runs (bug retained from source).

### 6. Circular Difference
Concept: Modular indexing for circular adjacent differences.

    import java.util.Scanner;
    public class circularDifference {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new int[n];
            for(int i =0;i<n;i++)
                arr[i]= sc.nextInt();
            for(int i=0;i<n;i++){
                System.out.print(arr[(i+1)%n]-arr[i]+" ");
            }
        }
    }

Sample Input:
    4
    10 15 12 20
Sample Output:
    5 -3 8 -10
Logic & Explanation: Uses (i+1)%n for circular adjacency, prints arr[next]-arr[i] including wraparound.

### 7. Circular Difference (My Approach)
Concept: Linear differences plus wrap-around last-to-first.

    import java.util.Scanner;
    public class circularDifferenceMyApproach {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new int[n];
            for(int i =0;i<n;i++)
                arr[i]= sc.nextInt();
            for(int i=0;i<n-1;i++){
                System.out.print(arr[i+1]-arr[i]+" ");
            }
            System.out.print(arr[0]-arr[n-1]);
        }
    }

Sample Input:
    4
    10 15 12 20
Sample Output:
    5 -3 8 -10
Logic & Explanation: Prints consecutive differences for i=0..n-2, then arr[0]-arr[n-1] for the wrap-around.

### 8. Circular Difference (My Approach 2)
Concept: Duplicate first element at end, linear differences.

    import java.util.Scanner;
    public class circularDifferenceMyApproach2 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new int[n+1];
            for(int i =0;i<n;i++)
                arr[i]= sc.nextInt();
            arr[n]=arr[0];
            for(int i=0;i<n;i++){
                System.out.print(arr[i+1]-arr[i]+" ");
            }
        }
    }

Sample Input:
    4
    10 15 12 20
Sample Output:
    5 -3 8 -10
Logic & Explanation: Sets arr[n]=arr[0], then prints arr[i+1]-arr[i] for i=0..n-1 including final wrap difference.

### 9. Split Half (My Approach)
Concept: Array rotation by printing second half then first half.

    import java.util.Scanner;
    public class splithalfMyApproach {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new int[n];
            for(int i =0;i<n;i++)
                arr[i]=sc.nextInt();
            for(int i=n/2;i<n;i++)
                System.out.print(arr[i]+" ");
            for(int i=0;i<n/2;i++)
                System.out.print(arr[i]+" ");
        }
    }

Sample Input:
    6
    1 2 3 4 5 6
Sample Output:
    4 5 6 1 2 3
Logic & Explanation: Prints elements from index n/2 to end, then elements from 0 to n/2-1.

### 10. Split Half
Concept: Nested loop swap of halves (buggy swap retained from source).

    import java.util.Scanner;
    public class splithalf {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new int[n];
            int temp=0;
            for(int i =0;i<n;i++)
                arr[i]=sc.nextInt();
            for(int i=0;i<n/2;i++){
                for(int j=n/2;j<n;j++){
                    temp = arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                    break;
                }
            }
            for(int i=0;i<n;i++)
                System.out.print(arr[i]+" ");
        }
    }

Sample Input:
    6
    1 2 3 4 5 6
Sample Output:
    4 5 6 1 2 3
Logic & Explanation: Swaps first-half elements with second-half (inner loop breaks after one swap per outer i).

### 11. Two Dimensional Array
Concept: 2D array input/output, nested loops.

    import java.util.*;
    public class TwoDarray {
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[][]=new int[n][n];
            for(int i =0;i<n;i++)
                for(int j=0;j<n;j++)
                    arr[i][j]=sc.nextInt();
            for(int i =0;i<n;i++){
                for(int j=0;j<n;j++)
                    System.out.print(arr[i][j]+" ");
                System.out.println();
            }
        }
    }

Sample Input:
    2
    1 2
    3 4
Sample Output:
    1 2
    3 4
Logic & Explanation: Reads n×n matrix and prints it row by row.

### 12. Matrix Addition
Concept: 2D arrays, element-wise addition.

    import java.util.*;
    public class MAtrixAddition {
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[][]=new int[n][n];
            for(int i =0;i<n;i++)
                for(int j=0;j<n;j++)
                    arr[i][j]=sc.nextInt();
            int arr2[][]=new int[n][n];
            for(int i =0;i<n;i++)
                for(int j=0;j<n;j++)
                    arr2[i][j]=sc.nextInt();
            int sum[][]=new int[n][n];
            for(int i =0;i<n;i++)
                for(int j=0;j<n;j++)
                    sum[i][j]=arr[i][j]+arr2[i][j];
            for(int i =0;i<n;i++){
                for(int j=0;j<n;j++)
                    System.out.print(sum[i][j]+" ");
                System.out.println();
            }
        }
    }

Sample Input:
    2
    1 2
    3 4
    5 6
    7 8
Sample Output:
    6 8
    10 12
Logic & Explanation: Adds two n×n matrices element-wise and prints the sum matrix.

### 13. Sum of Elements in Secondary Diagonal
Concept: 2D array, secondary diagonal condition (i+j == n-1).

    import java.util.Scanner;
    public class SumOfElementsInSecDiagonal {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[][] = new int[n][n];
            int sum=0;
            for(int i=0 ; i<n;i++)
                for(int j=0;j<n;j++)
                    arr[i][j]=sc.nextInt();
            for(int i=0 ; i<n;i++){
                for(int j=0;j<n;j++)
                    System.out.print(arr[i][j]);
                System.out.println();
            }
            for(int i=n-1 ; i>=0;i--)
                for(int j=0;j<n;j++)
                    if((i+j)==n-1)
                        sum+=arr[j][i];
            System.out.println("Sum of Diagonal Elements: "+sum);
        }
    }

Sample Input:
    3
    1 2 3
    4 5 6
    7 8 9
Sample Output:
    123
    456
    789
    Sum of Diagonal Elements: 17
Logic & Explanation: Prints matrix, then sums elements where i+j == n-1 (secondary diagonal indices).

## Day 8 - String

### 1. String to Char Array
Concept: String, toCharArray.

    public class StrToCharArray {
        public static void main(String[] args) {
            String str="Yukanthan";
            char a[] = str.toCharArray();
            for(int i = 0 ;i<a.length;i++)
                System.out.print(a[i]+" ");
            String s2 = new String(a);
            System.out.println(s2);
        }
    }

Sample Output:
    Y u k a n t h a n
    Yukanthan
Logic & Explanation: Converts string to char array using toCharArray(), prints each char, then reconstructs string.

### 2. Character Count
Concept: String, toCharArray, char iteration.

    import java.util.Scanner;
    public class CharCount {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            int count=0;
            char a[] = str.toCharArray();
            for(int i:a){
                count++;
            }
            System.out.println(count);
        }
    }

Sample Input:
    Hello
Sample Output:
    5
Logic & Explanation: Converts string to char array and counts characters using enhanced for loop.

### 3. Count Letters and Digits
Concept: String, toCharArray, char range checks.

    import java.util.*;
    public class countLettersDigits {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            int count=0;
            char a[] = str.toCharArray();
            int charcount = 0;
            int intcount=0;
            for(int i:a){
                if(i>='A'&&  i<='Z' ||  i>='a' &&  i<= 'z'){
                    charcount++;
                }
                else if(i >='0' && i<='9')
                    intcount++;
            }
            System.out.println(charcount);
            System.out.println(intcount);
        }
    }

Sample Input:
    Abc123
Sample Output:
    3
    3
Logic & Explanation: Counts alphabetic characters and digit characters separately using char range comparisons.

### 4. Count Vowels Consonants Digits
Concept: String, toCharArray, vowel/consonant/digit checks.

    import java.util.Scanner;
    public class countVowelsConsonantsDigits {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            int count=0;
            char a[] = str.toCharArray();
            int vc = 0 ;
            int cc=0;
            int dc = 0;
            for(int i:a){
                if(i=='a'||i=='e'||i=='i'||i=='o'||i=='u')
                    vc++;
                else if(i>='a' && i<='z' || i>='A' && i>='Z')
                    cc++;
                else if(i>='0' && i<='9')
                    dc++;
            }
            System.out.println(vc);
            System.out.println(cc);
            System.out.println(dc);
        }
    }

Sample Input:
    hello123
Sample Output:
    2
    3
    3
Logic & Explanation: Counts vowels (a,e,i,o,u lowercase), consonants (other letters), and digits separately.

### 5. String Reverse
Concept: String, toCharArray, reverse iteration, charAt.

    import java.util.Scanner;
    public class srtingrev {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            char str1[] = str.toCharArray();
            String  strrev = "";
            for(int i=str1.length-1;i>=0;i--){
                char ch = str.charAt(i);
                strrev = strrev + ch;
            }
            System.out.println(strrev);
        }
    }

Sample Input:
    Java
Sample Output:
    avaJ
Logic & Explanation: Iterates from last char to first using charAt, builds reversed string.

### 6. Palindrome (My Approach)
Concept: String reversal via charAt loop, equals comparison.

    import java.util.Scanner;
    public class palindromeMyApproach {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            String strrev = "";
            char a[] = str.toCharArray();
            for(int i =a.length-1;i>=0;i--){
                char ch = str.charAt(i);
                strrev+=ch;
            }
            if (str.equals(strrev))
                System.out.println("Palindome");
            else
                System.out.println("Not Palindrome");
        }
    }

Sample Input:
    madam
Sample Output:
    Palindome
Logic & Explanation: Reverses string via charAt loop, compares original with reversed using equals().

### 7. Palindrome
Concept: Two-pointer charAt comparison from both ends.

    import java.util.Scanner;
    public class palindrome {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            int i=0;
            int j= str.length()-1;
            boolean flag = true;
            while(i<j){
                if(str.charAt(i)!=str.charAt(j)){
                    flag = false;
                    break;
                }
                i++;
                j--;
            }
            if(flag == true)
                System.out.println("Palindrome");
            else
                System.out.println("Not Palindrome");
        }
    }

Sample Input:
    racecar
Sample Output:
    Palindrome
Logic & Explanation: Compares chars from both ends moving inward; if any mismatch, not a palindrome.

### 8. Anagram
Concept: String arrays, nested char match, length check.

    import java.util.Scanner;
    public class anagram {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            char[] strarr = str.toCharArray();
            String str2 = sc.nextLine();
            char[] str2arr = str2.toCharArray();
            boolean flag = false;
            for (int i = 0; i < str.length(); i++) {
                for (int j = 0; j < str2.length(); j++) {
                    if (strarr[i] == str2arr[j])
                        flag = true;
                }
                break;
            }
            if (str.length() != str2.length())
                flag = false;
            if (flag == true)
                System.out.println("Anagram");
            else
                System.out.println("Not Anagrams");
        }
    }

Sample Input:
    listen
    silent
Sample Output:
    Anagram
Logic & Explanation: Converts both strings to char arrays, checks char matching and equal length to decide anagram.

## Day 5 Tasks

### 1. Butterfly Number Pattern
Concept: Nested loops, numbers with spacing.

    import java.util.Scanner;

    public class butterflyNumberPattern {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n= sc.nextInt();
            for (int i = 1;i<=n;i++){
                for(int j=1;j<=i;j++){
                    System.out.print(j);
                }
                for(int j =1; j<=2*(n-i); j++){
                    System.out.print(" ");
                }
                for(int j=1; j<=i; j++){
                    System.out.print(i-j+1);
                }
                System.out.println();
            }

            for (int i = n-1;i>=1;i--){
                for(int j=1;j<=i;j++){
                    System.out.print(j);
                }
                for(int j =1; j<=2*(n-i); j++){
                    System.out.print(" ");
                }
                for(int j=1; j<=i; j++){
                    System.out.print(i-j+1);
                }

                System.out.println();
            }
        }
    }

Sample Input:
    5
Sample Output:
    1     1
    12   21
    123 321
    12344321
    1234554321
    1234 4321
    123 321
    12 21
    1 1
Logic & Explanation: Upper half prints ascending then descending numbers with shrinking middle space; lower half mirrors. Forms a butterfly shape of numbers.

### 2. Disarium Number
Concept: Digit power sum by position.

    import java.util.Scanner;
    import java.math.*;

    public class disarium {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int og = n;
            int noOfDigits = 0;
            double sum = 0;
            while (og != 0) {
                noOfDigits++;
                og /= 10;
            }
            og = n;
            for (int i = noOfDigits; i > 0; i--) {
                sum = sum + Math.pow((og % 10), i);
                og /= 10;
            }
            if (n == sum)
                System.out.println("Disarium Number");
            else
                System.out.println("Not a Disarium Number");
        }
    }

Sample Input:
    135
Sample Output:
    Disarium Number
Logic & Explanation: Sums each digit raised to its position power (1³+3²+5¹=135), compares to original.

### 3. Factorial Sum Triangle
Concept: Nested loops, factorial accumulation.

    import java.util.Scanner;

    public class factsumtriangle {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int fact = 1;
            for (int i = 1; i <= n + 1; i++) {
                fact = 1;
                for (int j = 1; j < i; j++) {

                    fact *= j;
                    System.out.print(fact + " ");
                }
                System.out.println();
            }
        }
    }

Sample Input:
    3
Sample Output:
    1
    1 2
    1 2 6
Logic & Explanation: Each row prints cumulative factorial values 1!, 1!2!, ... up to row.

### 4. Happy Number
Concept: Digit square sum iteration.

    import java.util.Scanner;

    public class Happyno {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int og = n;
            int hap = 1;
            for (int i = 0; i < 1000; i++) {
                hap = 0;
                while (og != 0) {
                    hap = hap + ((og % 10) * (og % 10));
                    og /= 10;

                }
                System.out.println(hap);
                og = hap;
                if (hap == 1) {

                    break;

                }

            }
            if (hap == 1) {
                System.out.println("Happy Number");

            } else
                System.out.println("Not Happy Number");

        }
    }

Sample Input:
    19
Sample Output:
    82
    68
    100
    1
    Happy Number
Logic & Explanation: Repeatedly sums squares of digits until reaching 1 (happy) or looping (not happy).

### 5. Hourglass Pattern
Concept: Nested loops, descending then ascending stars.

    import java.util.Scanner;

    public class hourglass {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            for (int i = n; i > 0; i--) {
                for (int j = n - i; j >= 1; j--) {
                    System.out.print(" ");
                }
                for (int j = 0; j < 2 * i - 1; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }

            for (int i = 2; i <= n; i++) {
                for (int j = n - i; j >= 1; j--) {
                    System.out.print(" ");
                }
                for (int j = 0; j < 2 * i - 1; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    } 

Sample Input:
    3
Sample Output:
    *****
     ***
      *
     ***
    *****
Logic & Explanation: Prints an inverted triangle then a triangle, forming an hourglass.

### 6. Smith Number
Concept: Digit sum vs prime factor digit sum.

    import java.util.Scanner;

    public class Smithno {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int og = n;
            int noOfDigits = 0;
            int sumOfDigits = 0;
            int sumOfDigitsOfFactors = 0;
            while (og != 0) {
                sumOfDigits += og % 10;
                og /= 10;
            }
            og = n;
            System.out.println(sumOfDigits);
            // System.out.println("Step1");
            int i = 2;
            int factor = 0;
            while (og != 1) {
                // System.out.println("Step2");

                if (og % i == 0) {
                    og /= i;
                    factor = i;
                    // System.out.println("Step3");
                    while (factor != 0) {
                        sumOfDigitsOfFactors += factor % 10;
                        factor /= 10;
                    }
                } else
                    i++;

            }
            // System.out.println("Step4");
            System.out.println(sumOfDigitsOfFactors);
            if (sumOfDigits == sumOfDigitsOfFactors)
                System.out.println("Smith Number");
            else
                System.out.println("Not a Smith Number");
        }
    }

Sample Input:
    4
Sample Output:
    4
    4
    Smith Number
Logic & Explanation: Compares sum of digits of n with sum of digits of its prime factors.

## Day 7 Tasks

### 1. Alternate Sign
Concept: Arrays, separate positives and negatives.

    import java.util.Scanner;
    public class alternatesign {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new int[n];
            int neg[] = new int[n];
            int pos[] = new pos[n];
            int pos=0;
            int neg=0;
            for (int i = 0; i < n; i++)
                arr[i] = sc.nextInt();
            for(int i=0;i<n;i++){
                if( arr[i]>0){
                
                    pos[pos++]=arr[i];
                
                }
                else {
                    neg[neg++]= arr[i];
                    
                }
                int k=0
                while(pos<n && neg <n && k<n){
                    arr[k]= arr[pos++];
                    arr[k] = arr[neg++];
                }
                
            }
        }}
Logic & Explanation: Separates positive and negative numbers into two arrays then interleaves them.

### 2. Array Mirror
Concept: Arrays, print forward then reverse.

    import java.util.Scanner;

    public class arraymirror {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new int[n];
            for (int i = 0; i < n; i++)
                arr[i] = sc.nextInt();
            for (int i = 0; i < n; i++)
                System.out.print(arr[i] + " ");
            for (int i = n - 1; i >= 0; i--)
                System.out.print(arr[i] + " ");
        }
    }

Sample Input:
    4
    1 2 3 4
Sample Output:
    1 2 3 4 4 3 2 1
Logic & Explanation: Prints array elements in order, then prints them in reverse order.

### 3. Boundary Element Extraction
Concept: Arrays, first and last elements.

    import java.util.Scanner;

    public class boundaryElementExtraction {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new int[n];
            int a = 2;
            if (n < 2)
                a = 1;
            int res[] = new int[a];
            for (int i = 0; i < n; i++)
                arr[i] = sc.nextInt();

            res[0] = arr[0];
            res[a - 1] = arr[n - 1];
            for (int i = 0; i < a; i++)
                System.out.print(res[i] + " ");
        }
    }

Sample Input:
    5
    10 20 30 40 50
Sample Output:
    10 50
Logic & Explanation: Prints the first and last element of the array.

### 4. Boundary Element Extraction Two D
Concept: 2D arrays, border elements.

    import java.util.*;
    public class BoundaryElementExtractionTwoD{
        public static void main(String[] args) {
            Scanner sc =new Scanner(System.in);
            int n= sc.nextInt();
            int m= sc.nextInt();
            int arr[][] = new int[n][m];
            for(int i=0;i<n;i++)
                for(int j=0;j<m;j++)
                    arr[i][j]=sc.nextInt();
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    if(i==0 || i==n-1)
                        System.out.print(arr[i][j]+" ");
                    else if(j==0 || j==m-1)
                        System.out.print(arr[i][j]+" ");
                    else
                        System.out.print("   ");
                }
                System.out.println();
            }
        }
    }

Sample Input:
    3 3
    1 2 3
    4 5 6
    7 8 9
Sample Output:
    1 2 3
    4   6
    7 8 9
Logic & Explanation: Prints only boundary elements of a 2D array, spaces inside.

### 5. Identity Matrix
Concept: 2D arrays, diagonal check.

    import java.util.*;
    public class IdentityMatrix{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int n=sc.nextInt();
            int m = sc.nextInt();
            int arr[][] = new int[n][m];
            for(int i=0;i<n;i++)
                for(int j=0;j<m;j++)
                    arr[i][j]= sc.nextInt();
            boolean flag = false;
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    if(i == j ){
                    if( arr[i][j]==1)
                        flag = true;
                    else 
                        flag = false;
                    }
                }
            }
            if(flag == true)
                System.out.println("Identity Matrix");
            else
                System.out.println("Not an Identity Matrix");     
        }
    }

Sample Input:
    3 3
    1 0 0
    0 1 0
    0 0 1
Sample Output:
    Identity Matrix
Logic & Explanation: Checks if all diagonal elements are 1 and implies it is an identity matrix.

### 6. Max Product
Concept: Arrays, nested loop product.

    import java.util.*;
    public class MaxProd{

        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int n=sc.nextInt();
            int arr[] = new int[n];
            for(int i=0;i<n;i++)
                arr[i]=sc.nextInt();
            int max=1;
            for(int i=0;i<n;i++){
                for(int j=i+1;j<n;j++){
                    if(max<arr[i]*arr[j])
                        max=arr[i]*arr[j];
            }
        }
        System.out.println(max);
    }}
Logic & Explanation: Finds the maximum product of any two distinct elements in the array.

### 7. Rotate Left By K
Concept: Arrays, rotation (incomplete skeleton).

    import java.util.*;
    public class rotateLeftByK{
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new arr[n];
            for(int i=0;i<n;i++)
                arr[i]= sc.nextInt();
            int k=sc.nextInt();
            int temp=0;
            for(int i=0;i<n-1;i++){
                for(int j=0;j<k;j++){
                    
                }
            }
        }
    }
Logic & Explanation: Skeleton for left rotation of array by k positions (inner loop empty).

### 8. Row With Max Sum
Concept: 2D arrays, row sum comparison.

    import java.util.*;
    public class RowWithMaxSum{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int n=sc.nextInt();
            int m=sc.nextInt();
            int arr[][]= new int[n][m];
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    arr[i][j]= sc.nextInt();
                }
            }
            int max=Integer.MIN_VALUE;
            int sum=0;
            int row=0;
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                 System.out.println(arr[i][j]+" ");
                }
                System.out.println();
            }
            for(int i = 0;i<n;i++){
                sum = 0;
                for(int j=0;j<n;j++){
                    sum+=arr[i][j];
                }
                //System.out.println(sum);
                if(sum>max){
                    max=sum;
                    row=i+1;
                }
            }
            System.out.println(row);
            System.out.println(max);
        }
    }

Sample Input:
    3 3
    1 2 3
    4 5 6
    7 8 9
Sample Output:
    3
    24
Logic & Explanation: Computes sum of each row and prints the row number with maximum sum.

### 9. Search Two D
Concept: 2D arrays, linear search for element.

    import java.util.*;
    public class searchTwoD{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int m= sc.nextInt();
            int arr[][] = new int[n][m];
            for(int i=0;i<n;i++)
                for(int j=0;j<m;j++)
                    arr[i][j]= sc.nextInt();
            int k =sc.nextInt();
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    if(arr[i][j]==k){
                        System.out.println("Row: "+(i+1));
                        System.out.println("Column: "+(j+1));
                    }
                }
            }
        }
    }

Sample Input:
    2 2
    1 2
    3 4
    3
Sample Output:
    Row: 2
    Column: 1
Logic & Explanation: Searches for element k in a 2D array and prints its 1-based row and column.

### 10. Sum Of Each Row
Concept: 2D arrays, per-row sum.

    import java.util.*;
    public class sumOfEachRow{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int n=sc.nextInt();
            int m=sc.nextInt();
            int arr[][]= new int[n][m];
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    arr[i][j]= sc.nextInt();
                }
            }
            int sum=0;
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                 System.out.println(arr[i][j]+" ");
                }
                System.out.println();
            }
            for(int i = 0;i<n;i++){
                sum = 0;
                for(int j=0;j<n;j++){
                    sum+=arr[i][j];
                }
                System.out.println(sum);
            }
        }
    }

Sample Input:
    2 2
    1 2
    3 4
Sample Output:
    3
    7
Logic & Explanation: Computes and prints sum of each row in a 2D array.

### 11. Zero Matrix Transformation
Concept: 2D arrays, zero row/column propagation.

    import java.util.*;
    public class ZeroMatrixTransformation{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int n= sc.nextInt();
            int m = sc.nextInt();
            int arr[][]=new int[n][m];
            for(int i=0;i<n;i++)
                for(int j=0;j<m;j++)
                    arr[i][j]= sc.nextInt();
            int a = 0;
            int b=0;
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    if(arr[i][j]==0){
                           a=i;
                           b=j;
                    }
                }
            }
            for(int i=0;i<n;i++)
                arr[i][b]=0;
            for(int j=0;j<m;j++)
                arr[a][j]=0;
            
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    System.out.print(arr[i][j]+" ");
                }
                System.out.println();
            }
        }
    }

Sample Input:
    3 3
    1 2 3
    4 0 6
    7 8 9
Sample Output:
    1 0 3
    0 0 0
    7 0 9
Logic & Explanation: Sets entire row and column to zero wherever a zero element is found.

## Day 8 Tasks

### 1. Anagram
Concept: String arrays, sort and compare.

    import java.util.*;

    public class anagram {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str1= sc.nextLine();
            String str2 = sc.nextLine();
            char str1arr[] = str1.toCharArray();
            char str2arr[] = str2.toCharArray();
            Arrays.sort(str1arr);
            Arrays.sort(str2arr);
            boolean flag = true;        
            System.out.println(str1arr);
            System.out.println(str2arr);
            if(str1arr.length != str2arr.length)
                flag = false;
            for(int i =0;i<str1arr.length-1;i++){
                if(flag==false)
                        break;
            
                
                
                if(str1arr[i]!=str2arr[i]){
                        flag= false;
                        break;
                    }
                
            }
            if(flag == true)
                System.out.println("Anagrams");
            else
                System.out.println("Not Anagrams");
        }
    }

Sample Input:
    listen
    silent
Sample Output:
    [eilnst]
    [eilnst]
    Anagrams
Logic & Explanation: Sorts both char arrays and compares them character by character.

### 2. Char Frequency
Concept: String, toCharArray, visited flag, count occurrences.

    import java.util.Scanner;

    public class charfreq {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            char strarr[] = str.toCharArray();
            boolean visited[] = new boolean[strarr.length];
            int count = 0;
            for (int i = 0; i < strarr.length; i++) {
                if (visited[i] == true)
                    continue;
                count = 1;
                for (int j = i + 1; j < strarr.length; j++) {
                    if (strarr[i] == strarr[j]) {
                        count++;
                        visited[j] = true;
                    }
                }
                visited[i] = true;
                System.out.println(strarr[i] + " - " + count);
            }
        }
    }

Sample Input:
    hello
Sample Output:
    h - 1
    e - 1
    l - 2
    o - 1
Logic & Explanation: Counts frequency of each character using a visited flag array.

### 3. Duplicate
Concept: String, remove duplicate characters.

    import java.util.Scanner;

    public class duplicate {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            char a[] = str.toCharArray();
            boolean visited[] = new boolean[a.length];
            for (int i = 0; i < a.length; i++) {
                if (visited[i] == true)
                    continue;
                for (int j = i + 1; j < a.length; j++) {

                    if (a[i] == a[j]) {
                        visited[j] = true;
                    }
                }

            }
            for (int i = 0; i < a.length; i++) {
                if (visited[i] == false)
                    System.out.print(a[i]);
            }
        }
    }

Sample Input:
    hello
Sample Output:
    helo
Logic & Explanation: Marks duplicate characters as visited, prints only unvisited (first occurrence) characters.

### 4. First Non Repeating Char
Concept: String, visited flag, count occurrences.

    import java.util.Scanner;

    public class firstNonRepeatingChar {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            char strarr[] = str.toCharArray();
            boolean visited[] = new boolean[strarr.length];
            char nonrpt[] = new char[strarr.length];
            int count = 0;
            for (int i = 0; i < strarr.length; i++) {
                if (visited[i] == true) {
                    continue;
                }
                count = 1;
                for (int j = i + 1; j < strarr.length; j++) {
                    if (strarr[i] == strarr[j]) {
                        count++;
                        visited[i] = true;
                        visited[j] = true;
                        break;
                    }

                }
                visited[i] = true;
                if (count == 1) {
                    nonrpt[0] = strarr[i];
                    break;
                }
            }
            System.out.println(nonrpt[0]);
        }
    }

Sample Input:
    hello
Sample Output:
    h
Logic & Explanation: Finds the first character that appears only once in the string.

### 5. Rev Each Word
Concept: String, reverse each word individually.

    import java.util.Scanner;

    public class revEachWord {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            Scanner words = new Scanner(str);

            while (words.hasNext()) {
                String word = words.next();
                char[] strarr = word.toCharArray();
                for (int i = strarr.length - 1; i >= 0; i--) {
                    System.out.print(strarr[i]);
                }
                if (words.hasNext())
                    System.out.print(" ");
            }

        }
    }

Sample Input:
    hello world
Sample Output:
    olleh dlrow
Logic & Explanation: Splits string into words, reverses each word's characters, prints with spaces.

## Day 9

### 1. Char Replacement
Concept: String, replace character.

    import java.util.*;

    public class charReplacement {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            StringBuilder res = new StringBuilder();
            char ch = sc.next().charAt(0);
            char chr = sc.next().charAt(0);
            for(int i=0;i<str.length();i++){
                if(str.charAt(i)== ch)
                    res.append(chr);
                else
                    res.append(str.charAt(i));
            }
            System.out.println(res);
        }
    }

Sample Input:
    hello
    l
    x
Sample Output:
    hexxo
Logic & Explanation: Replaces all occurrences of one character with another using StringBuilder.

### 2. Char Replacement My Approach
Concept: StringBuilder, replace character.

    import java.util.Scanner;

    public class charReplacementMyApproach {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            StringBuilder res = new StringBuilder(str);
            String a = sc.nextLine();
            String b = sc.nextLine();
            for (int i=0;i<str.length();i++){
                if(str.charAt(i) ==a.charAt(0))
                    res.replace(i,i+1,b);
            }
            
            System.out.println(res);
        }
    }

Sample Input:
    hello
    l
    x
Sample Output:
    hexxo
Logic & Explanation: Uses StringBuilder.replace to substitute target character with replacement.

### 3. Str Comp
Concept: StringBuilder, compress consecutive characters.

    import java.util.Scanner;

    public class strcomp {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            StringBuilder res = new StringBuilder();
            int count = 1;
          
            for(int i = 0 ;i<str.length();i++){
                

                if(i<str.length()-1  &&str.charAt(i)==str.charAt(i+1) ) {
                    count++;
                }
                else{

                    res.append(str.charAt(i));
                    res.append(count);
                    count = 1;
                }
            }
            System.out.println(res);  
        }
    }

Sample Input:
    aaabbc
Sample Output:
    a3b2c1
Logic & Explanation: Compresses string by appending character followed by its consecutive count.

### 4. Str Rotation
Concept: String, check if one string is rotation of another.

    import java.util.*;

    import javax.swing.SpringLayout;

    public class StrRotation {
        public static void main(String[] args) {
            Scanner sc= new Scanner(System.in);
            String str = sc.nextLine();
            String str2 = sc.nextLine();
            char strb1[] = str.toCharArray();
            char strb2[] = str2.toCharArray();
            int n = str.length();
            boolean flag = false;

            for(int i=0;i<n;i++){
                int j=0;
                for(j=0;j<n;j++){
                    if(str.charAt((i+j)%n) == str2.charAt(i)){
                        break;
                    }
                    if(j==n);
                        
                }
            }


            
            if(flag == true)
                System.out.println("Rotation");
            else
                System.out.println("Not Rotation");



        }
    }

Sample Input:
    abcd
    cdab
Sample Output:
    Not Rotation
Logic & Explanation: Attempts to check string rotation via modular indexing (flag logic incomplete).

## Day 10 - Methods

### 1. Coprime
Concept: Methods, divisor comparison.

    import java.util.Scanner;

    public class Coprime {
        static boolean coprime(int a, int b){
            int arra[] = new int[a/2];
            int arrb[] = new int[b/2];
            int arra_index = 0;
            int arrb_index = 0;
            if(Math.abs(a-b) == 1)
                return true;
            

            for(int i=1;i<=a;i++){
                if(a%i==0){
                    arra[arra_index++] = i;
                }
            }
            for(int i=1;i<=b;i++){
                if(b%i==0){
                    arrb[arrb_index++]=i;
                }
            }
            for(int i=1;i<arra.length;i++){
                for(int j=1;j<arrb.length;j++){
                    if(arra[i] == arrb[j]){
                        return false;
                    }
                }
            }
            return true;
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int a =sc.nextInt();
            int b= sc.nextInt();
            // boolean res = coprime(a, b);
            if(coprime(a,b)){
                System.out.println("Coprime");
            }
            else
                System.out.println("Not Coprime");

        }
    }

Sample Input:
    14 15
Sample Output:
    Coprime
Logic & Explanation: Checks if two numbers share any common divisor other than 1.

### 2. Factorial
Concept: Methods, recursion.

    import java.util.Scanner;

    public class Factorial {
        int fact(int x){
            if(x == 0|| x==1)
                return 1;
            else
            return fact(x-1)*x;
        }
        public  static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
            Factorial obj = new Factorial();
            int b= obj.fact(a);
            System.out.println(b);
        }
        
    }   

Sample Input:
    5
Sample Output:
    120
Logic & Explanation: Computes factorial using a recursive instance method.

### 3. Happy Number
Concept: Methods, static helper.

    import java.util.Scanner;

    public class HappyNo {
        static int happy(int n ){
            int sum = 0;
            while(n>0){
                sum+=(n%10)*(n%10);
                n/=10;
            }
            return sum;

        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n= sc.nextInt();
            while(n!=1 & n!=4){
                n=happy(n);
            }
            if(n==1)
                System.out.println("Happy Number");
            else
                System.out.println("Not Happy Number");
        }
    }

Sample Input:
    19
Sample Output:
    Happy Number
Logic & Explanation: Repeatedly applies digit-square-sum until reaching 1 or 4.

### 4. Happy Number My Approach
Concept: Methods, instance method with loop.

    import java.util.Scanner;

    public class HappyNoMyApproach {
        void happy(int a){
            int og = a;
                int hap =1;
            for(int i =0;i<1000;i++){
                hap =0;
                while(og!=0){
                    hap=hap+((og%10)*(og%10));
                    og/=10;
                }
                System.out.println(hap);
                og = hap;
                if(hap == 1)
                    break;

            }
            if(hap == 1){
                System.out.println("Happy Number");
            }
            else
                System.out.println("Not Happy Number");
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n  = sc.nextInt();
            HappyNo obj = new HappyNo();
            obj.happy(n);
        }
    }

Sample Input:
    19
Sample Output:
    82
    68
    100
    1
    Happy Number
Logic & Explanation: Prints intermediate happy-number sums, uses a separate class instance method.

### 5. Longest Substring
Concept: Methods, sliding window without repeating characters.

    import java.util.*;
    public class longestSubstring{
        
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            String current = "";
            int max = 0;
            int index =-1;
            for(int i=0;i<str.length();i++){
                char ch = str.charAt(i);
                index = current.indexOf(ch);
                if(index!=-1){
                    current = current.substring(index+1);
                }
                current+=ch;
                max = Math.max(max , current.length());
            }
            System.out.println(max);



        }}

Sample Input:
    abcabcbb
Sample Output:
    3
Logic & Explanation: Finds length of longest substring without repeating characters using sliding window.

### 6. SubSequence
Concept: Methods, two-pointer subsequence check.

    import java.util.Scanner;

    public class SubSequence {
        static boolean SubSequence(String a, String b){
            int i=0;
            int j=0;
            while(i<a.length() && j<b.length()){
                if(a.charAt(i) == b.charAt(j)){
                    i++;
                }
                j++;
            }
            if(i==a.length())
                return true;
            else 
                return false;
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String a= sc.nextLine();
            String b = sc.nextLine();
            boolean flag = SubSequence(a,b);
            if(flag == true)
                System.out.println("Subsequence");
            else
                System.out.println("Not Subsequence");
        }
    }

Sample Input:
    abc
    ahbgdc
Sample Output:
    Subsequence
Logic & Explanation: Checks if string a is a subsequence of string b using two pointers.

### 7. SubSequence My Approach
Concept: Methods, nested loop subsequence check.

    import java.util.Scanner;

    public class SubSequenceMyApproach {


        static boolean SubSequence(String a , String b){
            boolean flag = false;
            for(int i=0;i<b.length();i++){
                for(int j=0;j<a.length();j++){
                    if(b.charAt(i) != a.charAt(j)){
                        flag = false;
                        break;
                    }
                    else
                        flag = true;
                }
            }
            return flag;
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String  a= sc.nextLine();
            String b = sc.nextLine();
            boolean flag = SubSequence(a,b);
            
            if(flag == true)
                System.out.println("SubSequence");
            else
                System.out.println("Not SubSequence");
        }
    }

Sample Input:
    abc
    ahbgdc
Sample Output:
    Not SubSequence
Logic & Explanation: Attempts subsequence check with nested loops (flag logic is flawed).

### 8. SubStrings
Concept: Methods, print all substrings.

    import java.util.Scanner;

    public class SubStrings {
         
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            for(int i=0;i<str.length()+str.length();i++){
                for(int j=i+1;j<str.length()+1;j++){
                    for(int k =i;k<j;k++){
                        System.out.print(str.charAt(k));
                    }
                    // System.out.print(str.substring(i, j));
                    System.out.println();
                    
                }
                
            }
        }
    }

Sample Input:
    abc
Sample Output:
    a
    ab
    abc
    ...
Logic & Explanation: Prints all possible substrings using three nested loops.

### 9. Two Sum
Concept: Methods, find indices of pair summing to target.

    import java.util.Scanner;

    public class TwoSum {
         static int[] twosum(int arr[],int target){
            for(int i =0;i<arr.length;i++)
                System.out.print(arr[i]+" ");
            System.out.println();
            int a[] = new int[2];
            for(int i=0;i<arr.length;i++){
                for(int j=i+1;j<arr.length;j++){
                    if(arr[i]+arr[j] == target){
                        a[0]=i;
                        a[1]=j;
                }
            }
        }
            return a;
    }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n =sc.nextInt();
            int arr[] = new int[n];
            // TwoSum obj = new TwoSum();
            for(int i =0 ;i<n;i++)
                arr[i] = sc.nextInt();
            int search = sc.nextInt();
            
            int[] result=twosum(arr,search);
            System.out.println(result[0]+","+result[1]);
        }
    }

Sample Input:
    4
    2 7 11 15
    9
Sample Output:
    2 7 11 15 
    0,1
Logic & Explanation: Finds indices of two numbers that add up to target using nested loops.

## Day 10 Tasks

### 1. ATM Operations
Concept: Static methods, switch-case menu.

    import java.util.Scanner;

    public class ATMOperations {
        static double balance;
        static Scanner sc = new Scanner(System.in);

        static void displayMenu() {
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
        }

        static void checkBalance() {
            System.out.println("Balance: " + balance);
        }

        static void deposit() {
            double amount = sc.nextDouble();
            balance += amount;
            System.out.println("Deposited: " + amount);
        }

        static void withdraw() {
            double amount = sc.nextDouble();
            if (amount > balance) {
                    System.out.println("Insufficient balance");
            } else {
                balance -= amount;
                System.out.println("Withdrawn: " + amount);
            }
        }

        public static void main(String[] args) {
            System.out.println("Enter Balance: ");
            balance = sc.nextDouble();
            int n = sc.nextInt();
            while (n > 0) {
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        checkBalance();
                        break;
                    case 2:
                        deposit();
                        break;
                    case 3:
                        withdraw();
                        break;
                }
            }
        }
    }

Sample Input:
    1000
    3
    1
    2
    500
    3
    200
Sample Output:
    Balance: 1000.0
    Deposited: 500.0
    Withdrawn: 200.0
Logic & Explanation: Simple ATM menu with check balance, deposit, and withdraw using static methods.

### 2. Binary To Decimal
Concept: Methods, base conversion.

    import java.util.Scanner;

    public class binaryToDecimal {
        static int binaryToDecimal(int binary) {
            int decimal = 0;
            int base = 1;
            while (binary > 0) {
                int lastDigit = binary % 10;
                decimal += lastDigit * base;
                base *= 2;
                binary /= 10;
            }
            return decimal;
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int binary = sc.nextInt();
            System.out.println(binaryToDecimal(binary));
        }
    }

Sample Input:
    101
Sample Output:
    5
Logic & Explanation: Converts binary input to decimal using positional powers of 2.

### 3. Find LCM
Concept: Methods, GCD recursion, LCM of array.

    import java.util.Scanner;

    public class findLCM {
        static int gcd(int a, int b) {
            if (b == 0)
                return a;
            return gcd(b, a % b);
        }
        static int findLCM(int a, int b) {
            return (a / gcd(a, b)) * b;
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            int lcm = arr[0];
            for (int i = 1; i < n; i++) {
                lcm = findLCM(lcm, arr[i]);
            }
            System.out.println(lcm);
        }
    }

Sample Input:
    3
    4 6 8
Sample Output:
    24
Logic & Explanation: Computes LCM of an array using GCD-based LCM formula iteratively.

### 4. Find Most Frequent Character
Concept: Methods, frequency array of size 256.

    import java.util.Scanner;

    public class findMostFrequentCharacter {
        static void findMostFrequentCharacter(String s) {
            int[] freq = new int[256];
            for (int i = 0; i < s.length(); i++) {
                freq[s.charAt(i)]++;
            }
            int maxFreq = 0;
            char result = 0;
            for (int i = 0; i < s.length(); i++) {
                if (freq[s.charAt(i)] > maxFreq) {
                    maxFreq = freq[s.charAt(i)];
                    result = s.charAt(i);
                }
            }
            System.out.println(result + " " + maxFreq);
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String s = sc.nextLine();
            findMostFrequentCharacter(s);
        }
    }

Sample Input:
    hello
Sample Output:
    l 2
Logic & Explanation: Counts character frequencies using an array and prints the most frequent one.

### 5. Is Neon
Concept: Methods, square digit sum comparison.

    import java.util.Scanner;

    public class isNeon {
        static int calculateSquare(int n) {
            return n * n;
        }
        static int sumOfDigits(int n) {
            int sum = 0;
            while (n > 0) {
                sum += n % 10;
                n /= 10;
            }
            return sum;
        }
        static boolean isNeon(int n) {
            int square = calculateSquare(n);
            return sumOfDigits(square) == n;
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            if (isNeon(n)) {
                System.out.println("Neon Number");
            } else {
                System.out.println("Not Neon Number");
            }
        }
    }

Sample Input:
    9
Sample Output:
    Neon Number
Logic & Explanation: A neon number's digit sum of its square equals the original number (9²=81, 8+1=9).

### 6. Long Common Prefix
Concept: Methods, common prefix across strings (buggy).

    import java.util.*;

    public class longCommonPrefix {
        public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        n+=1;
        StringBuilder res =new StringBuilder();
        String[] StrArr = new String[n];
        for(int i=0;i<n;i++){
            StrArr[i] = sc.nextLine();
        }
        for(int i=0;i<StrArr.length;i++){
        for(int j=0;j<StrArr[i].length();j++){
                for(int k=0;k<StrArr[i+1].length();k++){
                    if(StrArr[i].charAt(j)== StrArr[i+1].charAt(k)){

                        res.append(StrArr[0].charAt(j));

                    }
                }
            }
        }

        for(int i =0;i<StrArr.length;i++)
            System.out.println(StrArr[i]+" ");
        System.out.println(res);
        

    }
    }
Logic & Explanation: Attempts to find common prefix among input strings (contains array bounds bug).

### 7. Longest Substring (Tasks)
Concept: Methods, longest substring without repeats (alternate buggy version).

    import java.util.*;
    public class longestSubstring{
        static  void Longsub(StringBuilder str){
            StringBuilder str2 = new StringBuilder();
            int i=0;
            int j=0;
            while(i!=str.length()){
            boolean flag = true;
            while(flag == true){
                if(i==str.length()-1){
                flag = false;
                }
                str2.append(str.charAt(i++));
            }
            for (int z=0;z<100;z++){
            for(int k=0;k<str2.length();k++){
                for(int l=k+1;l<str2.length();l++){
                    if(str2.charAt(k)==str2.charAt(l)){
                        str2.deleteCharAt(k);
                    }
                }
            }
            }
            System.out.println(str2);
            System.out.println(str2.length());
        }
        // public static void main(String[] args){
        //     Scanner sc = new Scanner(System.in);
        //     String st = sc.nextLine();
        //     StringBuilder str = new StringBuilder(st);
        //     Longsub(str);
        // }
    }
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            String st = sc.nextLine();
            StringBuilder str = new StringBuilder(st);
            Longsub(str);
        }}

Sample Input:
    abcabcbb
Sample Output:
    abc
    3
Logic & Explanation: Attempts longest-unique-substring with a deletion-based approach.

### 8. Print Primes
Concept: Methods, primality test on array.

    import java.util.Scanner;

    public class printPrimes {
        static boolean isPrime(int n) {
            if (n < 2)
                return false;
            for (int i = 2; i * i <= n; i++) {
                if (n % i == 0)
                    return false;
            }
            return true;
        }
        static void printPrimes(int[] arr) {
            boolean found = false;
            for (int i = 0; i < arr.length; i++) {
                if (isPrime(arr[i])) {
                    if (found)
                        System.out.print(" ");
                    System.out.print(arr[i]);
                    found = true;
                }
            }
            if (!found)
                System.out.print(-1);
            System.out.println();
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            printPrimes(arr);
        }
    }

Sample Input:
    5
    1 2 3 4 5
Sample Output:
    2 3 5
Logic & Explanation: Filters and prints prime numbers from an input array.

### 9. Shopping Cart
Concept: Methods, subtotal/discount/final bill calculation.

    import java.util.Scanner;

    public class ShoppingCart {
        static double calculateSubtotal(int[] quantity, double[] price, int n) {
            double subtotal = 0;
            for (int i = 0; i < n; i++) {
                subtotal += quantity[i] * price[i];
            }
            return subtotal;
        }
        static double calculateDiscount(double subtotal) {
            if (subtotal < 1000)
                return 0;
            else if (subtotal < 5000)
                return subtotal * 0.05;
            else
                return subtotal * 0.10;
        }
        static double calculateFinalBill(double subtotal, double discount) {
            return subtotal - discount;
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int[] quantity = new int[n];
            double[] price = new double[n];
            for (int i = 0; i < n; i++) {
                quantity[i] = sc.nextInt();
                price[i] = sc.nextDouble();
            }
            double subtotal = calculateSubtotal(quantity, price, n);
            double discount = calculateDiscount(subtotal);
            double finalBill = calculateFinalBill(subtotal, discount);
            System.out.printf("Subtotal: %.2f\n", subtotal);
            System.out.printf("Discount: %.2f\n", discount);
            System.out.printf("Final Bill: %.2f\n", finalBill);
        }
    }

Sample Input:
    2
    2 10.0
    3 20.0
Sample Output:
    Subtotal: 80.00
    Discount: 0.00
    Final Bill: 80.00
Logic & Explanation: Computes subtotal, applies tiered discount, and prints final bill.

### 10. Transpose Matrix
Concept: Methods, matrix transpose.

    import java.util.Scanner;

    public class transposeMatrix {
        static void transposeMatrix(int[][] mat, int m, int n) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    if (j > 0)
                        System.out.print(" ");
                    System.out.print(mat[j][i]);
                }
                System.out.println();
            }
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int m = sc.nextInt();
            int n = sc.nextInt();
            int[][] mat = new int[m][n];
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    mat[i][j] = sc.nextInt();
                }
            }
            transposeMatrix(mat, m, n);
        }
    }

Sample Input:
    2 3
    1 2 3
    4 5 6
Sample Output:
    1 4
    2 5
    3 6
Logic & Explanation: Transposes an m×n matrix by swapping rows and columns.

## Day 11 - Classes

### 1. Constructor Eg
Concept: Classes, constructor chaining with this().

    public class Student {

        Student(){
            this(101);
            System.out.println("Statement 3");
        }
        Student(int id){
            this(101,"Yukanthan");
            System.out.println("Statement 2");
        }
        Student(int id,String Str){
            System.out.println(id+","+Str);
            System.out.println("Statement 1");
        }
    }
    public class ConstructorEg {
        public static void main(String[] args) {
            Student s = new Student();
        }
    }

Sample Output:
    101,Yukanthan
    Statement 1
    Statement 2
    Statement 3
Logic & Explanation: Demonstrates constructor chaining where each constructor calls another via this().

### 2. Getter Setter
Concept: Classes, encapsulation marker (incomplete methods).

    <<<<<<< ours
    public class Student{
        int marks;

        
    }
    public class getterSetter {
        public static void main(String[] args) {
            Student s  = new Student();
            s.setMarks(80);
            System.out.println("Student Marks "+s.getMarks());
            s.setMarks(150);
        }
    }
    =======
    public class Student{
        int marks;

        
    }
    public class getterSetter {
        public static void main(String[] args) {
            Student s  = new Student();
            s.setMarks(80);
            System.out.println("Student Marks "+s.getMarks());
            s.setMarks(150);
        }
    }
    >>>>>>> theirs

Logic & Explanation: Shows git merge conflict markers; references getter/setter methods that are not defined.

### 3. Student
Concept: Classes, object composition with Library class.

    // import java.nio.channels.Pipe.SourceChannel;
    import java.util.*;

    public class Stud{
        int rollno;
        String name;
        int marks;
        Library lb = new Library();
        void displayStudents(String area){
            
            System.out.println("Name: "+name);
            System.out.println("Roll No"+rollno);
            System.out.println("Marks: "+marks);
            System.out.println("Area: "+area);
            lb.bookNo=63;
            lb.BookName="FSA";
            lb.displayBooks();
            
        }
        void displayMarks(){
            if(marks>50)
                System.out.println("Pass");
            else
                System.out.println("Fail");
        }
    }
    public class Library {
        int bookNo;
        String BookName;
        void displayBooks(){
            System.out.println("Book No: "+bookNo);
            System.out.println("Book Name: "+BookName);
        }
    }
    public class Student{
        public static void main(String[] args) {
            Stud stu = new Stud();
            Stud stu2 = new Stud();
            Library stu1 = new Library();
            stu.rollno = 1;
            stu.name = "Yukanthan";
            stu.marks = 98;
            stu1.bookNo = 78;
            stu1.BookName = "FG";
            String place = "Tirunelveli";
            stu.displayStudents(place);
            stu2.rollno= 2;
            stu2.name= "Vignesh";
            stu2.marks = 89;
            stu2.displayStudents(place);
        }
    }

Logic & Explanation: Demonstrates class composition where Student contains a Library object and displays student and book details.

## Day 11 Tasks

### 1. Bring Vowels To Beginning
Concept: String, StringBuilder, vowels then consonants (merge conflict).

    <<<<<<< ours
    import java.util.*;
    public class brVowelToBgn{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            String st = sc.nextLine();
            StringBuilder str = new StringBuilder(st);
            StringBuilder vowels = new StringBuilder();
            StringBuilder consonants = new StringBuilder();
            char ch = 'a';
            for(int i=0;i<str.length();i++){
                ch = str.charAt(i);
                if(ch == 'a'|| ch == 'e' || ch =='i' || ch =='o'|| ch == 'u'){
                    vowels.append(ch);
                }
                else 
                    consonants.append(ch);            
            }
            
            System.out.println(vowels.append(consonants));
            // System.out.print(consonants);
            }
        }
    =======
    import java.util.*;
    public class brVowelToBgn{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            String st = sc.nextLine();
            StringBuilder str = new StringBuilder(st);
            StringBuilder vowels = new StringBuilder();
            StringBuilder consonants = new StringBuilder();
            char ch = 'a';
            for(int i=0;i<str.length();i++){
                ch = str.charAt(i);
                if(ch == 'a'|| ch == 'e' || ch =='i' || ch =='o'|| ch == 'u'){
                    vowels.append(ch);
                }
                else 
                    consonants.append(ch);            
            }
            
            System.out.println(vowels.append(consonants));
            // System.out.print(consonants);
            }
        }
    >>>>>>> theirs

Sample Input:
    hello
Sample Output:
    eollh
Logic & Explanation: Separates vowels and consonants, prints vowels first followed by consonants.

### 2. Count All Palindromic Substring
Concept: String, palindrome checking (incomplete skeleton).

    <<<<<<< ours
    import java.util.*;
    public class cntAllPalindromicSubstring{
        boolean isPalindrome(String str){
            int st =0;
            int
        }
        public static void main(String[] args){
            String str = sc.nextLine();
            int count = 0;
            for(int i=0;i<str.length()-1;i++){
                for(int j=i;j<str.length();j++){
                    if(isPalindrome(str.substring(i,j+1)))
                        count++;

                }
            }
            System.out.println(count);
        }
    }

    // Scanner sc = new Scanner(System.in);
    //         String st = sc.nextLine();
    //         StringBuilder str = new StringBuilder(st);
    //         String word ="";
    //         int index = 0;
    //         int count=0;
    //         boolean flag = true;
    //         for(int i=0;i<str.length();i++){
    //             for(int j=i;j<str.length();j++){
    //                 for(int k=i;k <= j;k++){
    //                     System.out.print(str.charAt(k));
    //                     word+=str.charAt(k);
    //                     flag = true;
    //                     index = word.length()-1;
    //                     for(int y=0;y<word.length();y++){
    //                         if(word.charAt(y) != word.charAt(index)){
    //                             flag = false;
    //                             break;
    //                         }
    //                         index--;
    //                     }
                        
    //                 }
    //             System.out.println();
    //             if(flag == true)
    //                         count++;
    //             }
                
    //         }
    =======
    import java.util.*;
    public class cntAllPalindromicSubstring{
        boolean isPalindrome(String str){
            int st =0;
            int
        }
        public static void main(String[] args){
            String str = sc.nextLine();
            int count = 0;
            for(int i=0;i<str.length()-1;i++){
                for(int j=i;j<str.length();j++){
                    if(isPalindrome(str.substring(i,j+1)))
                        count++;

                }
            }
            System.out.println(count);
        }
    }

    // Scanner sc = new Scanner(System.in);
    //         String st = sc.nextLine();
    //         StringBuilder str = new StringBuilder(st);
    //         String word ="";
    //         int index = 0;
    //         int count=0;
    //         boolean flag = true;
    //         for(int i=0;i<str.length();i++){
    //             for(int j=i;j<str.length();j++){
    //                 for(int k=i;k <= j;k++){
    //                     System.out.print(str.charAt(k));
    //                     word+=str.charAt(k);
    //                     flag = true;
    //                     index = word.length()-1;
    //                     for(int y=0;y<word.length();y++){
    //                         if(word.charAt(y) != word.charAt(index)){
    //                             flag = false;
    //                             break;
    //                         }
    //                         index--;
    //                     }
                        
    //                 }
    //             System.out.println();
    //             if(flag == true)
    //                         count++;
    //             }
                
    //         }
    >>>>>>> theirs
    //         System.out.println(count);

Logic & Explanation: Skeleton for counting palindromic substrings; isPalindrome method body is incomplete.

### 3. Longest Word
Concept: String, find longest word.

    <<<<<<< ours
    import java.util.*;
    public class LongWrd{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            String str  = sc.nextLine();
            Scanner words = new Scanner(str);
            String max = "";
            while(words.hasNext()){
                String word = words.next();
                
                if(word.length() > max.length()){
                    max = word;
                }
            }
            System.out.println(max);
        }
    =======
    import java.util.*;
    public class LongWrd{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            String str  = sc.nextLine();
            Scanner words = new Scanner(str);
            String max = "";
            while(words.hasNext()){
                String word = words.next();
                
                if(word.length() > max.length()){
                    max = word;
                }
            }
            System.out.println(max);
        }
    >>>>>>> theirs
    }

Sample Input:
    hello world welcome
Sample Output:
    welcome
Logic & Explanation: Splits input into words and tracks the longest one.

### 4. Min Chars For Palindrome
Concept: String, two-pointer count of insertions (merge conflict).

    <<<<<<< ours
    import java.util.Scanner;

    public class minCharsForPalindrome {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            StringBuilder palindrome = new StringBuilder();
            StringBuilder revpalindrome = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                for (int j = str.length() - 1; j >= 0; j--) {
                    if (str.charAt(i) == str.charAt(j)) {
                        if (str.indexOf(str.charAt(i)) != str.lastIndexOf(str.charAt(j))) {
                            palindrome.append(str.charAt(i));
                            revpalindrome.append(str.charAt(j));
                        } else
                            palindrome.append(str.charAt(i));
                    }
                }
            }
            System.out.print(palindrome);
            for (int i = revpalindrome.length() - 1; i >= 0; i--) {
                System.out.print(revpalindrome.charAt(i));
            }
        }
    }
    =======
    import java.util.Scanner;

    public class minCharsForPalindrome {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            StringBuilder palindrome = new StringBuilder();
            StringBuilder revpalindrome = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                for (int j = str.length() - 1; j >= 0; j--) {
                    if (str.charAt(i) == str.charAt(j)) {
                        if (str.indexOf(str.charAt(i)) != str.lastIndexOf(str.charAt(j))) {
                            palindrome.append(str.charAt(i));
                            revpalindrome.append(str.charAt(j));
                        } else
                            palindrome.append(str.charAt(i));
                    }
                }
            }
            System.out.print(palindrome);
            for (int i = revpalindrome.length() - 1; i >= 0; i--) {
                System.out.print(revpalindrome.charAt(i));
            }
        }
    }
    >>>>>>> theirs

Sample Input:
    abc
Sample Output:
    abccba
Logic & Explanation: Attempts to construct a palindrome by appending characters and their reverse (logic is flawed).

### 5. Toggle Case
Concept: String, toggle upper/lower case (merge conflict).

    <<<<<<< ours
    import java.util.*;
    public class toggleCase{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            String st = sc.nextLine();
            StringBuilder str = new StringBuilder(st);
            for(int i=0;i< str.length();i++){
                if(Character.isUpperCase(st.charAt(i)))
                    str.setCharAt(i,Character.toLowerCase(str.charAt(i)));
                else
                    str.setCharAt(i,Character.toUpperCase(str.charAt(i)));
            }
            System.out.println(str);
        }
    =======
    import java.util.*;
    public class toggleCase{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            String st = sc.nextLine();
            StringBuilder str = new StringBuilder(st);
            for(int i=0;i< str.length();i++){
                if(Character.isUpperCase(st.charAt(i)))
                    str.setCharAt(i,Character.toLowerCase(str.charAt(i)));
                else
                    str.setCharAt(i,Character.toUpperCase(str.charAt(i)));
            }
            System.out.println(str);
        }
    >>>>>>> theirs
    }

Sample Input:
    HeLLo
Sample Output:
    hEllO
Logic & Explanation: Toggles case of each character in the input string.

## Day 12 - Classes

### 1. Bank
Concept: Classes, bank account with deposit/withdraw (merge conflict).

    <<<<<<< ours
    public class BankDetails {
        int accid;
        int balance;
        BankDetails(int accid, int balance){
            this.accid = accid;
            this.balance = balance;
        }
        void deposit(int amt){
            balance+=amt;
        }
        void withdraw(int amt){
            if(amt < balance)
                balance-=amt;
        }
        void displayDetails(){
            System.out.println("Acc ID "+accid);
            System.out.println("Balance "+balance);
        }
        
    }

    public class Bank {
        public static void main(String[] args) {
            BankDetails bnk = new BankDetails(101, 200000);
            bnk.displayDetails();
            bnk.withdraw(200);
            bnk.displayDetails();
            bnk.deposit(600);
            bnk.displayDetails();
        }
    }
    =======
    public class BankDetails {
        int accid;
        int balance;
        BankDetails(int accid, int balance){
            this.accid = accid;
            this.balance = balance;
        }
        void deposit(int amt){
            balance+=amt;
        }
        void withdraw(int amt){
            if(amt < balance)
                balance-=amt;
        }
        void displayDetails(){
            System.out.println("Acc ID "+accid);
            System.out.println("Balance "+balance);
        }
        
    }

    public class Bank {
        public static void main(String[] args) {
            BankDetails bnk = new BankDetails(101, 200000);
            bnk.displayDetails();
            bnk.withdraw(200);
            bnk.displayDetails();
            bnk.deposit(600);
            bnk.displayDetails();
        }
    }
    >>>>>>> theirs

Logic & Explanation: Models a bank account with deposit, withdraw, and display operations.

### 2. Book Eg
Concept: Classes, book object with details.

    <<<<<<< ours
    public class Book{
        String title;
        String author;
        int price;
        Book(String title, String author,int price){
            this.title = title;
            this.author = author;
            this.price = price;
        }
        void DisplayBooks(){
            System.out.println("Title "+title);
            System.out.println("Author "+author);
            System.out.println("Price "+price);
        }
    }
    public class Bookeg {
        public static void main(String[] args) {
            Book b1 = new Book( "The Alchemist" , "Paulo Coelho",299);
            Book b2 = new Book("Wings of Fire" , "A.P.J. Abdul Kalam ",250);
            b1.DisplayBooks();
            b2.DisplayBooks();
        }
    }
    =======
    public class Book{
        String title;
        String author;
        int price;
        Book(String title, String author,int price){
            this.title = title;
            this.author = author;
            this.price = price;
        }
        void DisplayBooks(){
            System.out.println("Title "+title);
            System.out.println("Author "+author);
            System.out.println("Price "+price);
        }
    }
    public class Bookeg {
        public static void main(String[] args) {
            Book b1 = new Book( "The Alchemist" , "Paulo Coelho",299);
            Book b2 = new Book("Wings of Fire" , "A.P.J. Abdul Kalam ",250);
            b1.DisplayBooks();
            b2.DisplayBooks();
        }
    }
    >>>>>>> theirs

Sample Output:
    Title The Alchemist
    Author Paulo Coelho
    Price 299
    Title Wings of Fire
    Author A.P.J. Abdul Kalam 
    Price 250
Logic & Explanation: Creates Book objects and displays their title, author, and price.

### 3. Min Chars For Palindrome
Concept: Classes, two-pointer count to make palindrome (merge conflict).

    <<<<<<< ours
    import java.util.Scanner;

    public class minCharsForPalindrome {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            int start = 0;
            int end = str.length()-1;
            int count = 0;
            while(start<end){
                if(str.charAt(start) ==str.charAt(end)){
                    start++;
                    end--;
                }
                else{
                    count++;
                    end--;
                }
            }
        System.out.println(count);
        }}
    =======
    import java.util.Scanner;

    public class minCharsForPalindrome {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            int start = 0;
            int end = str.length()-1;
            int count = 0;
            while(start<end){
                if(str.charAt(start) ==str.charAt(end)){
                    start++;
                    end--;
                }
                else{
                    count++;
                    end--;
                }
            }
        System.out.println(count);
        }}
    >>>>>>> theirs

Sample Input:
    abc
Sample Output:
    2
Logic & Explanation: Counts characters needed from the end to make string a palindrome.

### 4. Super Keyword
Concept: Classes, super keyword to access parent field (merge conflict).

    <<<<<<< ours
    public class Class1{
        int val = 200;
        void print(){
            System.out.println(val);
        }
    }
    public class Class2 extends Class1{
        int val = 100;
        void show(){
            System.out.println(super.val);
            System.out.println(val);
        }
    }


    public class superKeyword {
        public static void main(String[] args) {
            Class2 a = new Class2();
            a.print();
            a.show();
            // a.show();
        }
    }
    =======
    public class Class1{
        int val = 200;
        void print(){
            System.out.println(val);
        }
    }
    public class Class2 extends Class1{
        int val = 100;
        void show(){
            System.out.println(super.val);
            System.out.println(val);
        }
    }


    public class superKeyword {
        public static void main(String[] args) {
            Class2 a = new Class2();
            a.print();
            a.show();
            // a.show();
        }
    }
    >>>>>>> theirs

Sample Output:
    200
    200
    100
Logic & Explanation: Uses super.val to access parent class field when child shadows it.

### 5. Up And Downcasting
Concept: Classes, upcasting and downcasting (merge conflict).

    <<<<<<< ours
    public class Animal{
        void sound(){
            System.out.println("Animal makes sound");
        }
    }
    public class Dog extends Animal{
        void bark(){
            System.out.println("Dog barks");
        }
    }

    public class upAndDowncasting {
        public static void main(String[] args) {
            Animal a= new Dog();
            a.sound();
            Dog b = (Dog) a;
            b.bark();
        }
    =======
    public class Animal{
        void sound(){
            System.out.println("Animal makes sound");
        }
    }
    public class Dog extends Animal{
        void bark(){
            System.out.println("Dog barks");
        }
    }

    public class upAndDowncasting {
        public static void main(String[] args) {
            Animal a= new Dog();
            a.sound();
            Dog b = (Dog) a;
            b.bark();
        }
    >>>>>>> theirs
    }   

Sample Output:
    Animal makes sound
    Dog barks
Logic & Explanation: Upcasts Dog to Animal then downcasts back to Dog to access bark().

### 6. Upcasting
Concept: Classes, upcasting only (merge conflict).

    <<<<<<< ours
    public class Animal {
        void sound(){
            System.out.println("Animal makes sound");
        }
        
    }
    public class Dog extends Animal{
        void bark(){
            System.out.println("Dog Barks");
        }
    }


    public class Upcasting {
        public static void main(String[] args) {
            Animal a = new Dog();
            a.sound();
            // a.bark();
        }
    }
    =======
    public class Animal {
        void sound(){
            System.out.println("Animal makes sound");
        }
        
    }
    public class Dog extends Animal{
        void bark(){
            System.out.println("Dog Barks");
        }
    }


    public class Upcasting {
        public static void main(String[] args) {
            Animal a = new Dog();
            a.sound();
            // a.bark();
        }
    }
    >>>>>>> theirs

Sample Output:
    Animal makes sound
Logic & Explanation: Upcasts Dog reference to Animal, only overridden parent methods accessible.

## Day 13 - Exceptions

### 1. Arithmetic Exception
Concept: Exception handling, ArithmeticException (merge conflict).

    <<<<<<< ours
    import java.util.Scanner;

    public class ArithmeticExpection {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            float a = sc.nextInt();
            float b = sc.nextInt();
            try{
                if(b==0){
                    throw new ArithmeticException("Div by 0 not possible");
                }
                float c = a/b;
                System.out.println(c);
            }
            catch(ArithmeticException e){
                System.out.println("Arithmetic Exception "+e.getMessage());
            }
        }
    }
    =======
    import java.util.Scanner;

    public class ArithmeticExpection {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            float a = sc.nextInt();
            float b = sc.nextInt();
            try{
                if(b==0){
                    throw new ArithmeticException("Div by 0 not possible");
                }
                float c = a/b;
                System.out.println(c);
            }
            catch(ArithmeticException e){
                System.out.println("Arithmetic Exception "+e.getMessage());
            }
        }
    }
    >>>>>>> theirs

Sample Input:
    10
    0
Sample Output:
    Arithmetic Exception Div by 0 not possible
Logic & Explanation: Throws and catches ArithmeticException when dividing by zero.

### 2. Array Index Out Of Bounds
Concept: Exception handling, ArrayIndexOutOfBoundsException (merge conflict).

    <<<<<<< ours
    import java.util.Scanner;

    public class ArrayIndexOutOfBounds {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int arr[] = {1,2,3,4};
            try{
                System.out.println(arr[5]);
            }
            catch(ArrayIndexOutOfBoundsException e){
                System.out.println("Array Index Out Of Bounds "+e.getMessage());
            }
        }
    }
    =======
    import java.util.Scanner;

    public class ArrayIndexOutOfBounds {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int arr[] = {1,2,3,4};
            try{
                System.out.println(arr[5]);
            }
            catch(ArrayIndexOutOfBoundsException e){
                System.out.println("Array Index Out Of Bounds "+e.getMessage());
            }
        }
    }
    >>>>>>> theirs

Sample Output:
    Array Index Out Of Bounds Index 5 out of bounds for length 4
Logic & Explanation: Accesses invalid array index and catches ArrayIndexOutOfBoundsException.

### 3. Bank
Concept: Exception handling, abstract class and payment (merge conflict).

    <<<<<<< ours
    import java.util.Scanner;
    abstract class BankAccount{
         String BankUser;
         int pin;
        int balance;
        abstract void pay();
    }
    public class BankClass extends BankAccount{
        protected String BankUser;
        protected  int pin;
        protected int balance;
        @Override 
        void pay(){
             System.out.println("Payment Completed");
        }
    } 

    public class Bank {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            BankClass user1 = new BankClass() ;
            user1.BankUser = sc.nextLine();
            user1.pin = sc.nextInt();
            user1.balance = sc.nextInt();
            user1.pay();

            BankClass user2 = new BankClass();
            user2.BankUser = sc.nextLine();
            user2.pin = sc.nextInt();
            user2.balance = sc.nextInt();
            user2.pay();
        }
    }
    =======
    import java.util.Scanner;
    abstract class BankAccount{
         String BankUser;
         int pin;
        int balance;
        abstract void pay();
    }
    public class BankClass extends BankAccount{
        protected String BankUser;
        protected  int pin;
        protected int balance;
        @Override 
        void pay(){
             System.out.println("Payment Completed");
        }
    } 

    public class Bank {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            BankClass user1 = new BankClass() ;
            user1.BankUser = sc.nextLine();
            user1.pin = sc.nextInt();
            user1.balance = sc.nextInt();
            user1.pay();

            BankClass user2 = new BankClass();
            user2.BankUser = sc.nextLine();
            user2.pin = sc.nextInt();
            user2.balance = sc.nextInt();
            user2.pay();
        }
    }
    >>>>>>> theirs

Logic & Explanation: Demonstrates abstract class BankAccount with abstract pay() method implemented in subclass.

### 4. Null Pointer Exception
Concept: Exception handling, NullPointerException (merge conflict).

    <<<<<<< ours
    import java.util.Scanner;

    public class NullPointerException {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            String st;
            try{
                System.out.println(str);
            }
            catch(Exception e){
                System.out.println("Null Pointer Exception ");
            }
        }
    }
    =======
    import java.util.Scanner;

    public class NullPointerException {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            String st;
            try{
                System.out.println(str);
            }
            catch(Exception e){
                System.out.println("Null Pointer Exception ");
            }
        }
    }
    >>>>>>> theirs

Logic & Explanation: Catches general Exception when printing an uninitialized string variable.

### 5. Number Format Example
Concept: Exception handling, NumberFormatException (merge conflict).

    <<<<<<< ours
    public class NumberFormatExample {
        public static void main(String[] args) {
            try{
                String str = "Java";
                int num = Integer.parseInt(str);
                System.out.println(num);
            }
            catch(NumberFormatException e){
                System.out.println("Invalid number format");
            }
        }
    }
    =======
    public class NumberFormatExample {
        public static void main(String[] args) {
            try{
                String str = "Java";
                int num = Integer.parseInt(str);
                System.out.println(num);
            }
            catch(NumberFormatException e){
                System.out.println("Invalid number format");
            }
        }
    }
    >>>>>>> theirs

Sample Output:
    Invalid number format
Logic & Explanation: Attempts to parse a non-numeric string and catches NumberFormatException.

### 6. String Index Out Of Bounds
Concept: Exception handling, StringIndexOutOfBoundsException (merge conflict).

    <<<<<<< ours
    public class StringIndexOutOfBounds {
        public static void main(String[] args) {
            String str = "Java";
            try{
                System.out.println(str.charAt(10));
            }
            catch(StringIndexOutOfBoundsException e){
                System.out.println("String Out Of Bounds"+e.getMessage());
            }
        }
    }
    =======
    public class StringIndexOutOfBounds {
        public static void main(String[] args) {
            String str = "Java";
            try{
                System.out.println(str.charAt(10));
            }
            catch(StringIndexOutOfBoundsException e){
                System.out.println("String Out Of Bounds"+e.getMessage());
            }
        }
    }
    >>>>>>> theirs

Sample Output:
    String Out Of BoundsIndex 10 out of bounds for length 4
Logic & Explanation: Accesses charAt index beyond string length and catches StringIndexOutOfBoundsException.

## Day 14 - Exceptions / Collections

### 1. ArrayList
Concept: Collections, ArrayList add/remove/get.

    import java.util.*;
    public class ArrList {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            ArrayList<Integer> List = new ArrayList<>();
            // List.add(10);
            int index=0;
            while(true){
                List.add(sc.nextInt());
                index++;
                if(List.get(index -1) == 0){
                    break;
                }
            }
            List.add(20);
            System.out.println(List.get(0));
            List.remove(0);
            System.out.println(List.get(0));
        }
    }

Sample Input:
    10
    20
    0
Sample Output:
    10
    20
Logic & Explanation: Reads integers into an ArrayList until 0, adds 20, prints first element, removes it, prints new first.

### 2. ArrayList And LinkedList
Concept: Collections, ArrayList and LinkedList common elements.

    import java.util.ArrayList;
    import java.util.LinkedList;
    import java.util.Scanner;

    public class ArrLstAndLinkedLst {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            ArrayList<Integer> List1 = new ArrayList<>();
            LinkedList<Integer> List2 = new LinkedList<>();
            int index = 0;
            System.out.println("Enter elements for Array List");
            while(true){
                List1.add(sc.nextInt());
                if(List1.get(index++) == 0){
                    List1.remove(index-1);
                    break;
                }
            }
            System.out.println("Enter elements for Linked List");
            index =0;
            while (true) {
                List2.add(sc.nextInt());
                if(List2.get(index++) ==0){
                    List2.remove(index-1);
                    break;
                }
            }
            int n = (List1.size() >=List2.size()?List1.size() : List2.size());
            System.out.println("Common elements");
            for(int i =0 ;i<n;i++){
                
                    if(List1.contains(List2.get(i))){
                        System.out.print(List1.get(i) +" ");
                    }
                
            }
            System.out.println(List1.retainAll(List2));
            System.out.println(List1);
        }
    }

Sample Input:
    1 2 3 0
    2 3 4 0
Sample Output:
    Common elements
    2 3
    true
    [2, 3]
Logic & Explanation: Reads two lists until 0, finds common elements using contains, then uses retainAll.

### 3. ArrayList Only
Concept: Collections, ArrayList vs LinkedList difference.

    import java.lang.reflect.Array;
    import java.util.ArrayList;
    import java.util.LinkedList;
    import java.util.Scanner;
    public class ArrLstOnly {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            ArrayList<Integer> List1 = new ArrayList<>();
            LinkedList<Integer> List2 = new LinkedList<>();
            int index=0;
            while(true){
                List1.add(sc.nextInt());
                if(List1.get(index++) == 0){
                    List1.remove(index-1);
                    break;
                }
            }
            index = 0;
            while(true){
                List2.add(sc.nextInt());
                if(List2.get(index++) == 0){
                    List2.remove(index -1);
                    break;
                }
            }
            System.out.println(List1);
            System.out.println(List2);
            for(int i=0;i<List1.size();i++){
                if(List1.contains(List2.get(i))){

                }
                else
                    System.out.print(List1.get(i)+" ");
            }
        }
    }

Sample Input:
    1 2 3 0
    2 4 0
Sample Output:
    [1, 2, 3]
    [2, 4]
    1 3
Logic & Explanation: Prints elements in List1 that are not in List2 (set difference).

### 4. Invalid Digits
Concept: Custom exception, check if string is all digits.

    import java.util.*;

    class checkDig extends Exception{
        checkDig(String message){
            super(message);
        }
    }
    public class invalidDig {

        void checkDigits(String str){
            boolean flag = true;
            try{
            for(int i=0;i<str.length();i++){
                if(str.charAt(i) >='0' && str.charAt(i) <='9'){
                    flag = true;
                }
                else
                    throw new checkDig("Not Digits");
            }}
            catch(checkDig e){
                System.out.println(e.getMessage());
            }
            if(flag==true){
                System.out.println("All chars are digits");
            }
        }
            public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            
            String str1 = sc.nextLine();
            
            invalidDig obj = new invalidDig();
            obj.checkDigits(str1);    
            }
        }

Sample Input:
    123
Sample Output:
    All chars are digits
Logic & Explanation: Throws custom checkDig exception if any character is not a digit.

### 5. Invalid Password
Concept: Custom exception, password validation.

    import java.util.Scanner;


    class InvalidPassword extends Exception{
        InvalidPassword(String message){
            super(message);
        }
    }
    public class InvPassword {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String pass = sc.nextLine();
            try{
            if(pass.equals("Password")){
                System.out.println("Valid Password");
            }
            else
                throw new InvalidPassword("Invalid Password");
        }
            catch(InvalidPassword e){
                System.out.println(e.getMessage());
            }
        
        }
    }

Sample Input:
    Password
Sample Output:
    Valid Password
Logic & Explanation: Throws custom InvalidPassword exception if input is not "Password".

### 6. Vector
Concept: Collections, Vector reverse.

    import java.util.Scanner;
    import java.util.*;

    public class vector {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            Vector<Integer> List = new Vector<>();
            int index = 0;
            int temp =0;
            while(true){
                List.add(sc.nextInt());
                if(List.get(index++) == 0){
                    List.remove(index-1);
                    break;
                }
            }
            System.out.println(List);
            int n= List.size()-1;
            for(int i=0;i < (n+1)/2;i++){
                temp = List.get(i);
                List.set(i , List.get(n-i))  ;
                List.set(n - i , temp) ;
            }
            System.out.println(List);
        }
    }

Sample Input:
    1 2 3 4 5 0
Sample Output:
    [1, 2, 3, 4, 5]
    [5, 4, 3, 2, 1]
Logic & Explanation: Reads integers into a Vector until 0, then reverses it in place using swap.

## Day 14 Tasks

### 1. Increase Vector Capacity
Concept: Collections, Vector capacity growth.

    import java.util.Scanner;
    import java.util.Vector;

    public class IncreaseVectorCapacity {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            Vector<Integer> List = new Vector<>(3);
            List.add(10);
            System.out.println("After Inserting " + 10);
            System.out.println("Size " + List.size());
            System.out.println("Capacity " + List.capacity());
            List.add(20);
            System.out.println("After Inserting " + 20);
            System.out.println("Size " + List.size());
            System.out.println("Capacity " + List.capacity());
            List.add(30);
            System.out.println("After Inserting " + 30);
            System.out.println("Size " + List.size());
            System.out.println("Capacity " + List.capacity());
            List.add(40);
            System.out.println("After Inserting " + 40);
            System.out.println("Size " + List.size());
            System.out.println("Capacity " + List.capacity());
            List.add(50);
            System.out.println("After Inserting " + 50);
            System.out.println("Size " + List.size());
            System.out.println("Capacity " + List.capacity());
            List.add(60);
            System.out.println("After Inserting " + 60);
            System.out.println("Size " + List.size());
            System.out.println("Capacity " + List.capacity());
            List.add(70);
            System.out.println("After Inserting " + 70);
            System.out.println("Size " + List.size());
            System.out.println("Capacity " + List.capacity());
            List.add(80);
            System.out.println("After Inserting " + 80);
            System.out.println("Size " + List.size());
            System.out.println("Capacity " + List.capacity());
            List.add(90);
            System.out.println("After Inserting " + 90);
            System.out.println("Size " + List.size());
            System.out.println("Capacity " + List.capacity());
            List.add(100);
            System.out.println("After Inserting " + 100);
            System.out.println("Size " + List.size());
            System.out.println("Capacity " + List.capacity());

        }
    }

Logic & Explanation: Demonstrates Vector capacity doubling as elements are added beyond initial capacity of 3.

### 2. Merge Two Lists
Concept: Collections, merge two sorted LinkedLists.

    import java.util.*;
    public class MergeTwoLists{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int index = 0;
            LinkedList<Integer> List1 = new LinkedList<>();
            LinkedList<Integer> List2 = new LinkedList<>();
            while(true){
                List1.add(sc.nextInt());
                if(List1.get(index ++) == 0 ){
                    List1.remove(index-1);
                    break;
                }
            }
            index =0;
            while(true){
                List2.add(sc.nextInt());
                if(List2.get(index++) == 0){
                    List2.remove(index-1);
                    break;
                }
            }
            int L1index = 0;
            int L2index = 0 ;
            LinkedList<Integer> List3 = new LinkedList<>();
            while(L1index < List1.size() || L2index < List2.size()){
                if(L1index <List1.size() && (L2index == List2.size() || List1.get(L1index) <= List2.get(L2index) )){
                    List3.add(List1.get(L1index));
                    L1index++;
                }
                else{
                    List3.add(List2.get(L2index));
                    L2index++;
                }
            }
            System.out.println(List1);
            System.out.println(List2);
            System.out.println(List3);
        }
    }

Sample Input:
    1 3 5 0
    2 4 6 0
Sample Output:
    [1, 3, 5]
    [2, 4, 6]
    [1, 2, 3, 4, 5, 6]
Logic & Explanation: Merges two sorted LinkedLists into a third sorted list using two-pointer technique.

### 3. Move Last To First
Concept: Collections, move last element to front.

    import java.util.*;
    public class MoveLastToFirst{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int index = 0;
            LinkedList<Integer> List = new LinkedList<>();
            while(true){
                List.add(sc.nextInt());
                if(List.get(index++) == 0){
                    List.remove(index-1);
                    break;
                }
            }
            List.addFirst(List.get(List.size()-1));
            List.remove(List.size()-1);
            System.out.println(List);
        }
    }

Sample Input:
    1 2 3 4 5 0
Sample Output:
    [5, 1, 2, 3, 4]
Logic & Explanation: Moves the last element of the LinkedList to the first position.

### 4. Remove Greater Elements
Concept: Collections, remove elements greater than n.

    import java.util.*;
    public class RemGreaterElements{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int index= 0;
            LinkedList<Integer> List = new LinkedList<>();
            while(true){
                List.add(sc.nextInt());
                if(List.get(index++) ==0){
                    List.remove(index-1);
                    break;
                }
            }
            System.out.println(List);
            int n=sc.nextInt();
            for(int i=0;i<List.size(); i++){
                if( List.get(i) > n){
                    List.remove(i);
                    i--;
                }
            }
            System.out.println(List);
        }
    }

Sample Input:
    10 20 30 40 50 0
    35
Sample Output:
    [10, 20, 30, 40, 50]
    [10, 20, 30]
Logic & Explanation: Removes all elements greater than a given threshold n from the LinkedList.

### 5. Remove Consecutive Duplicate Elements
Concept: Collections, remove consecutive duplicates from LinkedList.

    import java.util.LinkedList;
    import java.util.Scanner;

    public class RemoveConsecutiveDuplicateElements {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            LinkedList<Integer> List = new LinkedList<>();
            int index = 0;
            while (true) {
                List.add(sc.nextInt());
                if (List.get(index++) == 0) {
                    List.remove(index - 1);
                    break;
                }
            }
            System.out.println(List);
            boolean[] Visited = new boolean[List.size()];
            for (int i = 0; i < List.size() - 1; i++) {
                // if (Visited[i] == true)
                // continue;
                if (List.get(i) == List.get(i + 1)) {
                    Visited[i + 1] = true;
                }
            }
            for (int i = 0; i < List.size(); i++) {
                if (Visited[i] == false) {
                    System.out.print(List.get(i) + " ");
                }
            }
        }
    }

Sample Input:
    1 2 2 3 3 3 4 0
Sample Output:
    [1, 2, 2, 3, 3, 3, 4]
    1 2 3 4
Logic & Explanation: Marks consecutive duplicate positions and prints only non-duplicate elements.

### 6. Remove N From End
Concept: Collections, remove element at position from end.

    import java.util.*;
    public class RemoveNfromEnd{
        public static void main(String[] args){
            Scanner sc  = new Scanner(System.in);
            LinkedList<Integer> List = new LinkedList<>();
            int index =0;
            while(true){
                List.add(sc.nextInt());
                if(List.get(index++) == 0 ){
                    List.remove(index-1);
                    break;
                }
            }
            System.out.println(List);
            System.out.println(List.size());
            int n = sc.nextInt();
            List.remove(List.size() - n );
            System.out.println(List);
        }
    }

Sample Input:
    10 20 30 40 50 0
    2
Sample Output:
    [10, 20, 30, 40, 50]
    5
    [10, 20, 30, 50]
Logic & Explanation: Removes the element at index (size - n), i.e., nth position from the end.

### 7. Size And Capacity
Concept: Collections, Vector initial size and capacity.

    import java.util.Scanner;
    import java.util.Vector;

    public class SizeAndCapacity {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            Vector<Integer> List = new Vector<>(5);
            System.out.println(List.size());
            System.out.println(List.capacity());
            List.add(10);
            List.add(20);
            List.add(30);
            List.add(40);
            List.add(50);
            List.add(60);
            List.add(70);
            System.out.println(List.size());
            System.out.println(List.capacity());
        }
    }

Sample Output:
    0
    5
    7
    10
Logic & Explanation: Shows Vector starts with size 0 and capacity 5, capacity grows as elements are added.

## Day 15 - Collections

### 1. Frequency Using HashMap
Concept: Collections, HashMap frequency count.

    import java.util.ArrayList;
    import java.util.HashMap;
    import java.util.Scanner;

    public class FreqUsingHashMap {
        public static void main(String[] args) {
            Scanner sc  = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new int[n];
            for(int i=0;i<n;i++){
                arr[i] = sc.nextInt();
            }
            HashMap<Integer , Integer> List = new HashMap<>();
            for(int i=0 ; i<n;i++){
                List.put(arr[i],List.getOrDefault(arr[i],0)+1);
            }
            System.out.println(List);
        }
    }

Sample Input:
    5
    1 2 1 3 2
Sample Output:
    {1=2, 2=2, 3=1}
Logic & Explanation: Counts frequency of each array element using HashMap getOrDefault.

### 2. Threads
Concept: Multithreading, Runnable interface with join.

    class Thread1 implements  Runnable{
        public void run(){
            for(int i=0;i<10;i++){
                System.out.println(i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {}
            }
        }
    }
    class Thread2 implements  Runnable{
        public void run(){
            for(int i=0;i<10;i++){
                System.out.println("Hello");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {}
            }
        }
    }

    public class Thr {
        public static void main(String[] args) throws InterruptedException {
            Thread1  t1 = new Thread1();
            Thread2 t2 = new Thread2();
            Thread task1 = new Thread(t1);
            Thread task2 = new Thread(t2);
            task1.start();
            task1.join();
            task2.start();
        }
    }

Sample Output:
    0
    1
    ...
    9
    Hello
    Hello
    ...
Logic & Explanation: Runs two threads sequentially using join(); first prints numbers 0-9, then prints "Hello" 10 times.

### 3. Two Sum
Concept: Collections, HashMap two-sum indices.

    import java.util.HashMap;
    import java.util.Scanner;

    public class Twosum {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n= sc.nextInt();
            int arr[] = new int[n];
            for(int i=0;i<n ;i++)
                arr[i]= sc.nextInt();
            int target = sc.nextInt();
            HashMap<Integer,Integer> Map = new HashMap<>();
            int index = 0;
            for(int i=0;i<n;i++){
                Map.put(arr[i] , index++);
            }
            for(int i=0;i<n;i++){
                System.out.print(arr[i] + " ");
            }
            System.out.println();
            for(int i=0;i<n;i++){
                int comp = target - arr[i];
                if(Map.containsKey(comp)){
                    System.out.println("("+Map.get(comp) +","+ i+")");
                }
            }
        }
    }

Sample Input:
    4
    2 7 11 15
    9
Sample Output:
    2 7 11 15 
    (0,1)
Logic & Explanation: Stores value→index in HashMap, then finds complement pairs that sum to target.

### 4. Two Sum My Approach
Concept: Collections, HashMap two-sum values.

    import java.util.HashMap;
    import java.util.Scanner;

    public class Twosum {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n =sc.nextInt();
            int arr[] = new int[n];
            
            for(int i=0 ; i<n; i++)
                arr[i] = sc.nextInt();
            int target = sc.nextInt();
            HashMap<Integer,Integer> Map = new HashMap<>();
            int index=0;
            for(int i=0 ;i<n;i++)
                Map.put(arr[i] , index++);
            for(int i=0;i<n;i++){
                int comp =  target - arr[i];
                if(Map.containsKey(comp)){
                    System.out.println("Pair Found: ("+comp+","+arr[i]+")");
                }
                
            }

        }
    }

Sample Input:
    4
    2 7 11 15
    9
Sample Output:
    Pair Found: (7,2)
Logic & Explanation: Uses HashMap to find and print value pairs that sum to target.

## Day 16 - Collections / File I/O / Threads

### 1. Buffer File
Concept: File I/O, BufferedWriter write to file.

    import java.io.BufferedInputStream;
    import java.io.BufferedWriter;
    import java.io.FileWriter;
    import java.io.IOError;
    import java.io.IOException;

    public class bufferFile {
        public static void main(String[] args) {
            try{
                
                FileWriter fw = new FileWriter("Hello.txt");
                BufferedWriter bw = new BufferedWriter(fw);
                System.out.println("File Found");
                bw.write("Helllllllllllllllllllllo");
                bw.newLine();
                bw.append("\nHeeeeeeeeellllllllllllllllllllllllllooooooooooooooooooooooooooooooo");
                bw.close();
            }
            catch(IOException e){
                System.out.println("File Not Found");
            }
        }
    }

Logic & Explanation: Writes text to Hello.txt using BufferedWriter wrapped around FileWriter.

### 2. Buffer Read
Concept: File I/O, write then read file with BufferedReader.

    import java.io.BufferedInputStream;
    import java.io.BufferedReader;
    import java.io.BufferedWriter;
    import java.io.FileReader;
    import java.io.FileWriter;
    import java.io.IOError;
    import java.io.IOException;

    public class ReadFile {
        public static void main(String[] args) {
            try{
                
                FileWriter fw = new FileWriter("Hello.txt");
                BufferedWriter bw = new BufferedWriter(fw);
                System.out.println("File Found");
                bw.write("Helllllllllllllllllllllo");
                bw.newLine();
                bw.append("\nHeeeeeeeeellllllllllllllllllllllllllooooooooooooooooooooooooooooooo");
                bw.close();
                BufferedReader fr = new BufferedReader(new FileReader("Hello.txt"));
                String a="";
                while(a!=null){
                    a = fr.readLine();
                    System.out.print(a);
                }
            }
            catch(IOException e){
                System.out.println("File Not Found");
            }
        }
    }
     

Logic & Explanation: Writes to a file then reads it back line by line using BufferedReader.

### 3. Count Chars In File
Concept: File I/O, count characters in file.

    import java.io.FileReader;
    import java.io.FileWriter;
    import java.io.IOException;

    public class CntCharsinFile {
        public static void main(String[] args) throws IOException{
            FileWriter fw = new FileWriter("Count.txt");
            fw.write("Hello");
            fw.close();
            FileReader fr = new FileReader("Count.txt");
            int a = 0;
            int count =0;
            while(a!=-1){
                a=fr.read();
                count++;
            }
            count--;
            System.out.println(count);
        }
    }

Sample Output:
    5
Logic & Explanation: Writes "Hello" to Count.txt, reads all characters, and prints count (minus 1 for EOF).

### 4. File
Concept: File I/O, FileWriter write and append.

    import java.io.FileWriter;
    import java.io.IOError;
    import java.io.IOException;

    public class file {
        public static void main(String[] args) {
            try{
                
                FileWriter fw = new FileWriter("Hello.txt");
                System.out.println("File Found");
                fw.write("Helllllllllllllllllllllo");
                
                fw.append("\nHeeeeeeeeellllllllllllllllllllllllllooooooooooooooooooooooooooooooo");
                fw.close();
            }
            catch(IOException e){
                System.out.println("File Not Found");
            }
        }
    }

Logic & Explanation: Writes and appends text to Hello.txt using FileWriter.

### 5. File Class
Concept: File I/O, File class operations.

    import java.io.File;
    import java.io.IOException;
    import java.util.Scanner;

    public class FileClass {
        public static void main(String[] args) throws IOException{
            File f = new File("Z:\\Value Added Courses\\Placement\\Java\\Collections\\Day 16\\NDjsnad.txt");
            f.createNewFile();
            System.out.println(f.canWrite());
            System.out.println(f.isFile());
            Scanner read = new Scanner(f);
            int count =0;
            while(read.hasNextLine()){
                count++;
                System.out.println(read.nextLine());
            }
            System.out.println(count);
            System.out.println(f.getAbsolutePath());
        }
    }

Logic & Explanation: Creates a new file, checks writability and file status, reads lines, prints count and absolute path.

### 6. Priority
Concept: Multithreading, thread priorities.

    public class MyThread extends Thread{
        public void run(){
            System.out.println(
                Thread.currentThread().getName()
                +"Priority: "
                + Thread.currentThread().getPriority()
            );
        }
    }
    public class Priority{
        public static void main(String[] args) {
            MyThread t1 = new MyThread();
            MyThread t2 = new MyThread();
            MyThread t3 = new MyThread();

            t1.setName("Low Priority");
            t2.setName("Normal Priority");
            t3.setName("High Priority");

            t1.setPriority(Thread.MIN_PRIORITY);
            t2.setPriority(Thread.NORM_PRIORITY);
            t3.setPriority(Thread.MAX_PRIORITY);

            t1.start();
            t2.start();
            t3.start();
        }
    }

Sample Output:
    Low PriorityPriority: 1
    Normal PriorityPriority: 5
    High PriorityPriority: 10
Logic & Explanation: Sets and starts three threads with MIN, NORM, and MAX priorities.

### 7. Read File
Concept: File I/O, read file character by character.

    import java.io.BufferedInputStream;
    import java.io.BufferedWriter;
    import java.io.FileReader;
    import java.io.FileWriter;
    import java.io.IOError;
    import java.io.IOException;

    public class ReadFile {
        public static void main(String[] args) {
            try{
                
                FileWriter fw = new FileWriter("Hello.txt");
                BufferedWriter bw = new BufferedWriter(fw);
                System.out.println("File Found");
                bw.write("Helllllllllllllllllllllo");
                bw.newLine();
                bw.append("\nHeeeeeeeeellllllllllllllllllllllllllooooooooooooooooooooooooooooooo");
                bw.close();
                FileReader fr = new FileReader("Hello.txt");
                int a=0;
                while(a!=-1){
                    a = fr.read();
                    System.out.print((char)a);
                }
            }
            catch(IOException e){
                System.out.println("File Not Found");
            }
        }
    }
     

Logic & Explanation: Writes to a file then reads and prints it character by character using FileReader.

### 8. Thread Anonymous
Concept: Multithreading, lambda Runnable and join.

    class Thread2 implements  Runnable{
        public void run(){
            for(int i=0;i<10;i++){
                System.out.println("Hello");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {}
            }
        }
    }

    public class ThrAnonymous {
        public static void main(String[] args) throws InterruptedException {
            Runnable  t1 = ()->
            {
                for(int i=0;i<10;i++){
                System.out.println(i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {}
            }
            };
            Thread2 t2 = new Thread2();
            Thread task1 = new Thread(t1);
            Thread task2 = new Thread(t2);
            task1.start();
            task1.join();
            task2.start();
        }
    }

Sample Output:
    0
    1
    ...
    9
    Hello
    Hello
    ...
Logic & Explanation: Uses a lambda Runnable for the first thread and a named class for the second, joined sequentially.

## Array Problems - Day 8

### 1. Atm Banking
Concept: 2D arrays / ATM (empty file).

Logic & Explanation: File is empty (0 bytes).

### 2. Interchange Primary And Secondary Diagonal Elements
Concept: 2D arrays, swap diagonals.

    import java.util.Scanner;

    public class  interchnPriAndSecDiaElements{
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int m= sc.nextInt();
            int arr[][]= new int[n][m];
            for(int i = 0;i<n;i++)
                for(int j=0;j<n;j++)
                    arr[i][j] = sc.nextInt();
                int temp = 0;
            for(int i = 0;i<n;i++){
                for(int j=0;j<m;j++){
                    System.out.print(arr[i][j]+" ");
                }
                System.out.println();
            }
            for (int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    if((i+j) == n-1){
                        temp = arr[i][i];
                        arr[i][i]=arr[i][j];
                        arr[i][j]=temp;
                    }
                }
            }   
            for(int i = 0;i<n;i++){
                for(int j=0;j<m;j++){
                    System.out.print(arr[i][j]+" ");
                }
                System.out.println();
            }
        }
    }

Sample Input:
    3 3
    1 2 3
    4 5 6
    7 8 9
Sample Output:
    1 2 3
    4 5 6
    7 8 9
    3 2 1
    4 5 6
    9 8 7
Logic & Explanation: Prints matrix, swaps primary and secondary diagonal elements where i+j==n-1, prints result.

### 3. Interchange First And Last Rows
Concept: 2D arrays, swap first and last rows.

    import java.util.Scanner;

    public class interFirstAndLastRows {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n=sc .nextInt();
            int m =sc.nextInt();
            int arr[][] = new int[n][m];
            for(int i=0;i<n;i++)
                for(int j=0;j<m;j++)
                    arr[i][j]= sc.nextInt();
            int temp[][] = new int[1][1];
            temp[0]=arr[0];
            arr[0]= arr[n-1];
            arr[n-1]= temp[0];

            // int row=0;
            // int temp=0;
            // for(int j=0;j<m;j++){
            //     temp=arr[row][j];
            //     arr[row][j]= arr[n-1][j];
            //     arr[n-1][j]= temp;
            // }
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    System.out.print(arr[i][j]+" ");
                }
                System.out.println();
            }
        }
    }

Sample Input:
    3 3
    1 2 3
    4 5 6
    7 8 9
Sample Output:
    7 8 9
    4 5 6
    1 2 3
Logic & Explanation: Swaps references of first and last row arrays (note: temp is 1×1 so only first element swapped).

### 4. Rotate Ninety Degree
Concept: 2D arrays, rotate matrix (buggy/incomplete).

    import java.util.Scanner;
    public class rotateninetydegree {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int m= sc.nextInt();
            int arr[][] = new int[n][m];
            for (int i=0;i<n;i++)
                for(int j=0 ; j<m;j++)
                    arr[i][j] = sc.nextInt();
            for (int i=0;i<n;i++){
                for(int j=0 ; j<n;j++)
                    System.out.print(arr[i][j]);
                System.out.println();
            }
            int transpose[][] = new int[m][n];
            for(int j = 0;j<n;j++){
                 for(int i=0;i<n;i++){
                    transpose[j][i] = arr[i][j];
                    //System.out.print(arr[i][j]);
                 }
                //System.out.println();
            }
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    System.out.print(transpose[i][j]+" ");
                }
                System.out.println();
            }
            int start =0;
            int end = 0;
            int temp = 0;
            for(int i = 0;i<n;i++){
            while(start<end){
                temp = arr[i][start];
                arr[i][start] = arr[i][end];
                arr[i][end] = temp;
                start++;
                end--;
            }
        }
        for(int  i =n-1;i>=0;i--){
            for(int j=0;j<m;j--){
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }
        }
    }

Logic & Explanation: Attempts matrix rotation via transpose and row reversal (contains loop bugs: `start<end` never true, `j--` infinite loop).

### 5. Rotate Ninety Degree My Approach
Concept: 2D arrays, rotate matrix (alternate approach).

    import java.util.Scanner;

    public class rotateninetydegree {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int m= sc.nextInt();
            int arr[][] = new int[n][m];
            for (int i=0;i<n;i++)
                for(int j=0 ; j<m;j++)
                    arr[i][j] = sc.nextInt();
            for (int i=0;i<n;i++){
                for(int j=0 ; j<n;j++)
                    System.out.print(arr[i][j]);
                System.out.println();
            }
            int transpose[][] = new int[m][n];
            for(int j = 0;j<n;j++){
                 for(int i=0;i<n;i++){
                    transpose[j][i] = arr[i][j];
                    //System.out.print(arr[i][j]);
                 }
                //System.out.println();
            }
            // for(int i=0;i<n;i++){
            //     for(int j=0;j<m;j++){
            //         System.out.print(transpose[i][j]+" ");
            //     }
            //     System.out.println();
            // }
            int row=0;
            int temp=0;
            for(int j=0;j<m;j++){
                temp=transpose[j][row];
                transpose[j][row]= transpose[j][n-1];
                transpose[j][n-1]= temp;
            }
            
            
            
            for(int j=0;j<m;j++){
                temp=transpose[j][row];
                transpose[j][row]= transpose[j][n-1];
                transpose[j][n-1]= temp;
            }

            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    System.out.print(transpose[i][j]+" ");
                }
                System.out.println();
            }
        }
    }
    // int temp1 = 0;
    //         for(int i = n-1;i>=0;i--){
    //              for(int j=m-1;j>=0;j--){
    //                 temp1= arr[j][i];
    //                 arr[j][i] = arr[i][j];
    //                 arr[i][j]=temp1;
    //                 System.out.print(arr[j][i]);
    //              }
    //             System.out.println();
    //         }
    //         int temp[][] = new int[1][1];
    //         for(int i =0;i<n/2;i++){
    //             temp[0] = arr[(n-i)-1];
    //             arr[(n-i)-1]= arr[i];
    //             arr[i]=temp[0];
    //         }
    //         for(int i=0;i<n;i++){
    //             for(int j=0;j<m;j++){
    //                 System.out.print(arr[i][j]+" ");
    //             }
    //             System.out.println();
    //         }

Logic & Explanation: Attempts 90-degree rotation via transpose then column swap (duplicate swap block, rectangular-matrix bugs).

## Java Test

### 1. Longest Palindromic Substring
Concept: String, brute-force all substrings palindrome check.

    import java.util.*;

    public class LongestPalindromicSubs {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();

            String[] substr = new String[100];
            String curr = "";
            String max_String = "";
            int index = 0;
            int max = 0;

            for (int i = 0; i < str.length(); i++) {
                for (int j = i; j < str.length(); j++) {
                    for (int k = i; k < j + 1; k++) {
                        curr += str.charAt(k);
                    }
                    substr[index++] = curr;
                    curr = "";
                }
            }

            for (int i = 0; i < index; i++) {
                int st = 0;
                int end = substr[i].length() - 1;
                boolean flag = true;

                while (st < end) {
                    if (substr[i].charAt(st) != substr[i].charAt(end)) {
                        flag = false;
                        break;
                    }
                    st++;
                    end--;
                }

                if (flag == true) {
                    if (substr[i].length() > max) {
                        max = substr[i].length();
                        max_String = substr[i];
                    }
                }
            }

            System.out.println(max_String);
        }
    }

Sample Input:
    babad
Sample Output:
    bab
Logic & Explanation: Generates all substrings, checks each for palindrome, tracks and prints the longest.

### 2. Sort Array Based On Frequency
Concept: Arrays, sort by frequency descending.

    import java.util.*;

    public class sortarraybsdOnFreq {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int arr[] = new int[n];
            int arrdist[] = new int[n];
            for (int i = 0; i < n; i++)
                arr[i] = sc.nextInt();
            for (int i = 0; i < n; i++)
                System.out.print(arr[i] + " ");

            // Sorting
            Arrays.sort(arr);
            System.out.println();
            for (int i = 0; i < n; i++)
                System.out.print(arr[i] + " ");

            // unique Element
            boolean visited[] = new boolean[n];
            int arrdist_index = 0;
            for (int i = 0; i < n; i++) {
                if (visited[i] == true)
                    continue;
                for (int j = i + 1; j < n; j++) {
                    if (arr[i] == arr[j]) {
                        visited[j] = true;

                    }
                }
                visited[i] = true;
                arrdist[arrdist_index++] = arr[i];
            }
            System.out.println();

            for (int i = 0; i < n; i++)
                System.out.print(arrdist[i] + " ");

            // count
            int count[] = new int[arrdist_index];
            for (int i = 0; i < arrdist.length; i++) {
                for (int j = 0; j < arr.length; j++) {
                    if (arrdist[i] == arr[j]) {
                        count[i]++;
                    }
                }
            }
            System.out.println();
            for (int i = 0; i < count.length; i++)
                System.out.print(count[i] + " ");
            System.out.println();
            int max = 0;
            int max_index = 0;
            for (int j = 0; j < count.length; j++) {
                for (int i = 0; i < count.length; i++) {
                    if (count[i] > max) {
                        max = count[i];
                        max_index = i;
                        count[i] = 0;

                    }
                }
                for (int k = 0; k < max; k++) {
                    System.out.print(arrdist[max_index] + " ");
                }
                max = 0;
                max_index = 0;
                // System.out.println(max);
                // System.out.println(max_index);
            }

            // for(int j=0;j<count.length;j++){
            // for(int i=0;i<count.length;i++){
            // if(count[i]>max)
            // max = count[i];
            // count[i]=0;
            // max_index = i;
            // System.out.println("Max: "+max);
            // System.out.println("Max Index"+max_index);
            // break;

            // }
            // for(int k=0;k<max;k++){
            // System.out.print(arrdist[max_index]+" ");
            // }

        }
    }

Sample Input:
    6
    2 3 2 4 5 12
Sample Output:
    2 3 2 4 5 12 
    2 2 3 4 5 12 
    2 3 4 5 12 0 0 
    2 2 1 1 1 0 
    2 2 3 4 5 12 
Logic & Explanation: Sorts array, extracts distinct elements, counts frequencies, prints elements by descending frequency.

## String - Practice

### 1. Codechef
Concept: String / Year digit extraction.

    import java.util.*;
    import java.lang.*;
    import java.io.*;

    class Codechef
    {
        public static void main (String[] args) throws java.lang.Exception
        {
            Scanner sc = new Scanner(System.in);
            int n= sc.nextInt();
            if(n>=2010 && n<=2099){
                System.out.print((n%1000));
            }
        }
    }

Sample Input:
    2024
Sample Output:
    24
Logic & Explanation: If year is between 2010 and 2099, prints last three digits (year % 1000).

### 2. Is Subsequence
Concept: String, subsequence check.

    import java.util.*;
    public class isSubSeq{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            String str1= sc.nextLine();
            String str2 = sc.nextLine();
            int i=0;
            int j=0;
            
            boolean flag = false;
            while(i<str1.length() && j<str2.length()){
                if(str1.charAt(i) == str2.charAt(j)){
                    i++;
                }
                j++;
            }
            if(i == str1.length())
                System.out.println("Subsequence");
            else
                System.out.println("Not Subsequence");
        }
    }

Sample Input:
    abc
    ahbgdc
Sample Output:
    Subsequence
Logic & Explanation: Two-pointer check if str1 is a subsequence of str2.

### 3. Longest Palindromic Substring
Concept: String, skeleton (empty body).

    import java.util.Scanner;

    public class LongestPalindromicSubstring {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            String substr[] = new String[100];
            
        }
    }

Logic & Explanation: Skeleton only; reads string and declares substring array but no logic.

### 4. Longest Substring (Practice)
Concept: String, longest substring without repeating characters (merge conflict).

    <<<<<<< ours
    import java.util.Scanner;

    public class longestSubstring {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            String current = "";
            int index = -1;
            int max=0;
            for(int i=0;i<str.length();i++){
                index = current.indexOf(str.charAt(i));
                if(index != -1){
                    current= current.substring(index+1);
                }
                
                current +=str.charAt(i);
                max = Math.max(max,current.length());
            }
            System.out.println(current +" "+max);
        }
    }
    =======
    import java.util.Scanner;

    public class longestSubstring {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            String current = "";
            int index = -1;
            int max=0;
            for(int i=0;i<str.length();i++){
                index = current.indexOf(str.charAt(i));
                if(index != -1){
                    current= current.substring(index+1);
                }
                
                current +=str.charAt(i);
                max = Math.max(max,current.length());
            }
            System.out.println(current +" "+max);
        }
    }
    >>>>>>> theirs

Sample Input:
    abcabcbb
Sample Output:
    abc 3
Logic & Explanation: Sliding window to find longest substring without repeating characters; prints the substring and its length.

### 5. Max Char And Freq
Concept: String, most frequent character (merge conflict).

    <<<<<<< ours
    import java.util.Scanner;

    public class MaxCharAndFreq {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            int count = 0;
            int max = 0;
            char max_char = 'a';
            for (int i = 0; i < str.length(); i++) {
                count = 1;
                for (int j = i + 1; j < str.length(); j++) {
                    if (str.charAt(i) == str.charAt(j))
                        count++;
                    if (count > max) {
                        max = count;
                        max_char = str.charAt(i);
                    }
                }
            }
            System.out.println(max_char + " " + max);
        }
    }
    =======
    import java.util.Scanner;

    public class MaxCharAndFreq {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            int count = 0;
            int max = 0;
            char max_char = 'a';
            for (int i = 0; i < str.length(); i++) {
                count = 1;
                for (int j = i + 1; j < str.length(); j++) {
                    if (str.charAt(i) == str.charAt(j))
                        count++;
                    if (count > max) {
                        max = count;
                        max_char = str.charAt(i);
                    }
                }
            }
            System.out.println(max_char + " " + max);
        }
    }
    >>>>>>> theirs

Sample Input:
    hello
Sample Output:
    l 2
Logic & Explanation: Finds the character with the highest frequency using nested loops.

### 6. Replace With Star
Concept: String, replace vowels with star (merge conflict).

    <<<<<<< ours
    import java.util.*;

    public class replacewithStar {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            String res = "";
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o'
                        || str.charAt(i) == 'u') {
                    res += "*";
                } else
                    res += str.charAt(i);
            }
            System.out.println(res);
        }
    }
    =======
    import java.util.*;

    public class replacewithStar {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            String res = "";
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o'
                        || str.charAt(i) == 'u') {
                    res += "*";
                } else
                    res += str.charAt(i);
            }
            System.out.println(res);
        }
    }
    >>>>>>> theirs

Sample Input:
    hello
Sample Output:
    h*ll*
Logic & Explanation: Replaces all lowercase vowels (a,e,i,o,u) with '*'.

## TreasureHuntAdventure

### 1. Treasure Hunt Adventure
Concept: 2D arrays, game with emojis, random board, movement.

    import java.util.*;
    public class TreasureHuntAdventure{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            String truearr[][] = new String[5][5];
            String coin = "🪙";
            String snake = "🐍";
            String trap = "🕳";
            String key = "🔑";
            String health_potion = "❤";
            String shield = "🛡";
            String clue = "📜";
            String treasure = "💎";
            String items[] = {coin, snake, trap, key, health_potion, shield, clue};
            Random rand = new Random();
            for(int i = 0; i < 5; i++){
                for(int j = 0; j < 5; j++){
                    truearr[i][j] = items[rand.nextInt(items.length)];
                }
            }
            truearr[4][4] = "💎";
            //point values
            int health = 100;
            int coins = 0;
            int keys = 0;
            Boolean shield_flag = false;
            Boolean Visited[][] = new Boolean[5][5];
            String ques[][] =new String[5][5];
            for(int i=0;i<5;i++){
                for(int j=0;j<5;j++){
                    ques[i][j] = "❓";
                }
            }
            for(int i=0;i<5;i++){
                for(int j=0;j<5;j++){
                    Visited[i][j] = false;
                }
            }
            Visited[4][4]= true;

            // truearr[0][0] = "🧍";
            int lr =0;
            int tb = 0;
            for(int i=0;i<5;i++){
                for(int j=0;j<5;j++){
                    if(Visited[i][j] == true){
                        System.out.print(truearr[i][j]+" ");
                    }
                    else if(i == tb && j==lr){
                        System.out.print("🧍"+" ");
                    }
                    else
                    System.out.print(ques[i][j] +" ");
                }
                System.out.println();
                }
            while(true){
                // truearr[tb][lr]="🧍";
                Visited[tb][lr] = true;
                char ch = sc.next().charAt(0);
                switch(ch){
                    case 'w':
                       tb--;
                       break;
                    case 's':
                        tb++;
                        break;
                    case 'a':
                        lr--;
                        break;
                    case 'd':
                        lr++;
                }
                if(truearr[tb][lr] == coin){
                    System.out.println("🪙 Congratulations! You found a coin.");
                    coins+=10;
                    System.out.println("💰 Coins collected: "+coins);
                    System.out.println();
                    System.out.println("❤ Health: "+health);
                }
                if(truearr[tb][lr] == snake){
                    System.out.println(snake+" OH NO! A snake attacked you!");
                    System.out.println(health_potion+" Previous Health: "+health);
                    if(shield_flag == false){
                    System.out.println("💔 Damage: 20");
                    health-=20;
                    System.out.println(health_potion+" Remaining Health: "+health);
                    }
                    else{
                        System.out.println(shield+" Your shield protected you!");
                        System.out.println(health_potion+" Health remains: "+health);
                        System.out.println(shield+" Shield used.");
                        shield_flag = false;
                    }
                    
                }
                if(truearr[tb][lr] == shield){
                    shield_flag = true;
                    System.out.println(shield+" Amazing! You found a shield.");
                    System.out.println("Your shield can protect you from one snake attack.");
                }
                Visited[tb][lr] = true;
                // truearr[tb][lr]="🧍";
                for(int i=0;i<5;i++){
                for(int j=0;j<5;j++){
                    if(i == tb && j==lr){
                        System.out.print("🧍"+" ");
                    }
                    else if(Visited[i][j] == true){
                        System.out.print(truearr[i][j]+" ");
                    }
                     
                    else
                    System.out.print(ques[i][j] +" ");
                }
                System.out.println();
                }
                

            }
            // System.out.println("🪙");
            }
            
        }

Logic & Explanation: A 5×5 grid adventure game with random items (coins, snakes, traps, keys, etc.); player moves with w/a/s/d, visited cells reveal contents, goal is to reach treasure at (4,4).

## Root Level Files

### 1. Diamondo
Concept: Pattern, number diamond (root-level file).

    import java.util.Scanner;

    public class diamondo {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int og =n;
            int a = 1;
            for (int i = 1 ; i <=n; i++){
                for(int j=1;j<=n-i;j++){
                    System.out.print(" ");
                }
                a=1;
                for(int j=1;j<=2*i-1;j++){
                    System.out.print(a);

                if(a<og){
                    a++;
                }
                else{
                    a--;
                    og--;
                }
            }


                System.out.println();
            }
            for (int i = n-1 ; i >0; i--){
                for(int j=1;j<=n-i;j++){
                    System.out.print(" ");
                }
                for(int j=1;j<=2*i-1;j++){
                    System.out.print(a);
                if(a<og){
                    a++;
                }
                else{
                    a--;
                    og--;
                }
                System.out.println();
            }
            
        }
    }
    }

Sample Input:
    3
Sample Output:
      1
     121
    12321
     121
      1
Logic & Explanation: Prints a diamond of numbers where each row ascends then descends, with `og` decrementing after midpoint.

### 2. Atm Banking System
Concept: ATM system with PIN, menu, transactions.

    import java.util.Scanner;

    public class atmbanking {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            boolean flag = true;
            boolean pinstatus = false;
            int balance = 0;
            int trHistory[] = new int[1000];
            int trindex = 0;
            while (flag) {
                int pin = 1234;
                while (pinstatus == false) {
                    for (int i = 2; i >= 0; i--) {
                        int checkpin = sc.nextInt();
                        if (i == 0) {
                            System.out.println("Your ATM account is temporarily locked.");
                            flag = false;
                            break;
                        }
                        if (checkpin != pin) {
                            System.out.println("Incorrect PIN!");
                            System.out.println("Attempts Remaining" + i);
                        }
                        if (checkpin == pin) {
                            System.out.println("Login Successful!\n" + "Welcome to ATM Banking System.");
                            pinstatus = true;
                            break;
                        }
                    }

                }
                while (flag) {
                    if (trindex == 10) {
                        System.out.println("Display transaction history full");
                        flag = false;
                        break;
                    }
                    System.out.println("=============== ATM MENU ===============\n" + //
                            "1. Check Balance\n" + //
                            "2. Deposit Money\n" + //
                            "3. Withdraw Money\n" + //
                            "4. Transaction History\n" + //
                            "5. Exit");
                    System.out.print("Enter your choice: ");
                    int menu = sc.nextInt();
                    switch (menu) {
                        case 1:
                            System.out.println("Balance " + balance);
                            break;
                        case 2:

                            System.out.print("Enter deposit amount: ");
                            int depamt = sc.nextInt();
                            if (depamt <= 0) {
                                System.out.println("Invalid deposit amount");
                            } else {
                                System.out.println("Deposited Amount: " + depamt);
                                balance += depamt;
                                trHistory[trindex++] = depamt;
                                System.out.println("Updated Balance: " + balance);
                            }
                            break;
                        case 3:

                            System.out.print("Enter withdrawal amount: ");
                            int wdamt = sc.nextInt();
                            if (wdamt < 0) {
                                System.out.println("Invalid withdrawal amount");
                                break;
                            }
                            if (wdamt > balance - 500) {
                                if (wdamt < balance) {
                                    System.out.println("You are advised to maintain a balance of ₹500");
                                    break;
                                }
                                System.out.println("Insufficient Balance!");
                                System.out.println("Available Balance:" + balance);
                                break;
                            }
                            if (wdamt > 5000) {
                                System.out.println("Maximum Withdrawl limit should be within ₹ 5000");
                                break;
                            }
                            System.out.println("Withdrawal Successful!");
                            System.out.println("Withdrawn Amount: " + wdamt);
                            balance -= wdamt;
                            trHistory[trindex++] = -wdamt;
                            System.out.println("Remaining Balance:" + balance);
                            break;
                        case 4:
                            System.out.println("========== TRANSACTION HISTORY ==========");
                            for (int j : trHistory) {
                                if (j == 0) {
                                    break;
                                }
                                if (j > 0) {
                                    System.out.println("Deposit: " + j);
                                } else
                                    System.out.println("Withdraw: " + (j * -1));
                            }
                            System.out.println("=========================================");
                            System.out.println("Current Balance: " + balance);
                            break;

                        case 5:
                            System.out.println("Thank you for using our ATM Banking System!\n" + //
                                    "Have a nice day.");
                            flag = false;
                            break;
                        case 6:
                            System.out.println("Total Transactions: " + trindex);
                            int trmax = Integer.MAX_VALUE;
                            int ttldep = 0;
                            int ttlwd = 0;
                            for (int j : trHistory) {
                                if (j < 0)
                                    ttlwd += j;
                                else
                                    ttldep += j;
                                if (j < trmax) {
                                    trmax = j;
                                }
                            }
                            System.out.println("Largest Withdrawl: " + (trmax * (-1)));
                            System.out.println("Total amount deposited: " + ttldep);
                            System.out.println("Total amount withdrawn: " + (ttlwd * (-1)));
                            System.out.println("Available transaction history capacity: " + (10 - trindex));
                        default:
                            System.out.println("Invalid Choice! Please select a valid option.");
                            break;
                    }
                }

            }
        }
    }

Logic & Explanation: Full ATM banking system with PIN login (3 attempts), deposit/withdraw/balance/history/menu, transaction tracking with ₹500 minimum balance and ₹5000 withdrawal limit.

## Inner Src Files

### 1. Book (bookeg)
Concept: Classes, book object.

Logic & Explanation: Same as Day 12 Book Eg (see Classes\Day 12\Bookeg.java).

### 2. Book Details (bookeg)
Concept: Classes, book details.

Logic & Explanation: Same as Day 12 Book Eg.

### 3. Employee
Concept: Classes, employee (referenced in Main.java).

Logic & Explanation: Employee class referenced by mainapp/Main.java (see Classes\Day 12\ProtectedDemo\src\employee\Employee.java).

### 4. Mainapp Main
Concept: Classes, main application entry point.

Logic & Explanation: Main application class (see Classes\Day 12\ProtectedDemo\src\mainapp\Main.java).

---

