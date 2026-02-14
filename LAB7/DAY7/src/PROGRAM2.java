import java.util.Scanner;
public class PROGRAM2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the numbers to be divided");
        int a = sc.nextInt();
        int b = sc.nextInt();
        if(b==0) {
            try {
                int c = a / b;
            } catch (ArithmeticException e) {
                System.out.println("Division by zero");
            } finally {
                System.out.println("ArithmeticException caught by try-catch-finally block");
            }
        }
        else {
            System.out.println("No errors and the division produces the result : "+(a/b));
        }
    }
}
