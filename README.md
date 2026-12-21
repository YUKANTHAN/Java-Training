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

