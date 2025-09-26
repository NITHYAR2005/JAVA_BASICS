
/*public class Java1 {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        
    }
    
}
*/
import java.util.Scanner;

public class primitive{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // int
        System.out.print("Enter an int value: ");
        int i = sc.nextInt();

        // char (no direct method, so we take string and pick first char)
        System.out.print("Enter a char value: ");
        char c = sc.next().charAt(0);

        // float
        System.out.print("Enter a float value: ");
        float f = sc.nextFloat();

        // Display values
        System.out.println("\n--- You Entered ---");
        System.out.println("int: " + i);
        System.out.println("char: " + c);
        System.out.println("float: " + f);

        sc.close();
    }
}
