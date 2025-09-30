import java.util.*;
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number");
        try{
            double num = sc.nextDouble();
            if(num<0){
                System.out.println("Enter a positive number");
            }
            else{
                double sqrt = Math.sqrt(num);
                System.out.println("Square root is " + sqrt);
            }
        }catch (Exception e) {
            System.out.println("Please Enter a number.");
        }
        sc.close();
    }
}