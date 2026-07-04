import java.util.Scanner;
class Reverse {
    public static void main(String []args){
    Scanner input= new Scanner(System.in);
    int n = 123;
    int reverse;
    while (n>0){
        int digit=n%10;
        reverse=n*10+digit;
        n=n/10;
    }
       System.out.println(n); 
    }  
}