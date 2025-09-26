import java.util.Scanner;

public class IntVsLong{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input 1: Number of students in a school (int)
        System.out.print("Enter the number of students in your school: ");
        int students = sc.nextInt();  // int is enough
        System.out.println("Number of students (int): " + students);

        // Input 2: Distance from Earth to Sun in kilometers (long)
        System.out.print("Enter the distance from Earth to Sun in km: ");
        long distanceToSun = sc.nextLong();  // long needed for large numbers
        System.out.println("Distance from Earth to Sun (long): " + distanceToSun + " km");

        sc.close();
    }
}
