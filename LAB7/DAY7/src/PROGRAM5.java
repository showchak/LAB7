class CheckArgument extends Exception{
    String tostring(){
        return "CheckArgument";
    }
}
public class PROGRAM5 {
    public static void main(String[] args){
        try{
            if(args.length<4){
                throw new CheckArgument();
            }
            int sum = 0;
            for(int i=0;i<args.length;i++){
                int num = Integer.parseInt(args[i]);
                sum = sum + (num*num);

            }
            System.out.println(sum);
        }
        catch (CheckArgument e){
            System.out.println("Exception Occured : "+e);
        }
    }
}
