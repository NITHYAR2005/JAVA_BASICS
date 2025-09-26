import java.util.Scanner;
public class AddingFloat{
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the value 1:");
    float num1 = sc.nextFloat();
    System.out.print("Enter the value 2:");
    float num2 = sc.nextFloat();
    float sum = num1+num2;
    System.out.println("the sum of numbers is:" +sum);
    sc.close();
 }


}
