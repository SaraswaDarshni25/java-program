import java.util.Scanner;
class NumberAnalysis {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int temp = n, sum = 0, rev = 0, count = 0;
while (temp > 0) {
int digit = temp % 10;
sum += digit;
rev = rev * 10 + digit;
count++;
temp /= 10;
}
temp = n;
int arm = 0;
while (temp > 0) {
int digit = temp % 10;
arm += (int)Math.pow(digit, count);
temp /= 10;
}
boolean prime = true;
if (n <= 1)
prime = false;
for (int i = 2; i <= n / 2; i++) {
if (n % i == 0) {
prime = false;
break;
 }
}
System.out.println("NumberAnalysis");
System.out.println("\nOriginal Number: " + n);
System.out.println("Sum of Digits: " + sum);
System.out.println("Reverse Number: " + rev);
System.out.println("Digit Count: " + count);
System.out.println("Palindrome: " + (n == rev ? "Yes" : "No"));
System.out.println("Armstrong: " + (n == arm ? "Yes" : "No"));
System.out.println("Prime: " + (prime ? "Yes" : "No"));
System.out.println("Factorial of Digit Sum: " + fact(sum));
sc.close();
}
static long fact(int n) {
if (n == 0 || n == 1)
return 1;
return n * fact(n - 1);
}
}
