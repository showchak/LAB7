import java.util.Scanner;
public class PROGRAM3 {
    void Processinput(int n){
        if(n<0){
            System.out.println("Caught the exception :");
            throw new ArithmeticException("NegativeNumberException: number should be positive");
        }
        else
            System.out.println("The Double of the number is : "+(2*n));
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number : ");
        int num = sc.nextInt();
        PROGRAM3 pp = new PROGRAM3();
        pp.Processinput(num);
    }
}
