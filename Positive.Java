import java.util.Scanner;
class Positive{
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        int a=in.nextInt();
        if(a>0){
            System.out.println("value is positive");
        }
        else if(a<0){
            System.out.println("value is negative");
        }
        else{
            System.out.println("value is zero");
        }
    }
}