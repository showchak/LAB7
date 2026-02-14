import java.util.Scanner;
class hrsException extends Exception{
    String msg(){
        return "Exception occurred:  InvalidHourException";
    }
}
class minException extends Exception{
    String msg(){
        return "Exception occurred:  InvalidMinuteException";
    }
}
class secException extends Exception{
    String msg(){
        return "Exception occurred:  InvalidsecException";
    }
}
public class PROGRAM4 {
    int hrs;
    int min;
    int sec;
    void getTime() throws hrsException,minException,secException{
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter hours : ");
        hrs = sc.nextInt();
        System.out.println("Enter min : ");
        min = sc.nextInt();
        System.out.println("Enter sec : ");
        sec = sc.nextInt();

        if(hrs>24 || hrs<0){
            throw new hrsException();
        }

        if(min>60 || min<0){
            throw new minException();
        }

        if(sec>60 || min<0){
            throw new secException();
        }

        System.out.println("Correct Time-> " + hrs + ":" + min + ":" + sec);
    }
    public static void main(String[] args){
        PROGRAM4 p = new PROGRAM4();
        try {
            p.getTime();
        }
        catch (hrsException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e);
        } catch (minException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e);
        } catch (secException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e);
        }
    }
}
