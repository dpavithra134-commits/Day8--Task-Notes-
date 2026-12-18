import java.util.Scanner;
public class Magic{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a number:");
        int number = sc.nextInt();
        int a = number;
        int b = number % 10;
        for(int i = number;i>=10;i=i/10){
            a = i/10;
        }
        int sum = a+b;
        int product = a*b;
        int result = sum + product;
        System.out.println("sum :" +sum);
        System.out.println("product :" +product);
        System.out.println("Result:" +result);
        if(result == number){
            System.out.print("Magical Number");
        }else{
            System.out.print("Not Magical Number");
        }
    }
}