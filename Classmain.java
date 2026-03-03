import java.util.Scanner;
import java.util.Arrays;

public class SortNamesProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of names:");
        int n = sc.nextInt();
        sc.nextLine();

        String[] names = new String[n];

        for(int i = 0; i < n; i++) {
            System.out.println("Enter name " + (i+1) + ":");
            names[i] = sc.nextLine();
        }

        Arrays.sort(names);

        System.out.println("\nNames in Alphabetical Order:");
        for(String name : names) {
            System.out.println(name);
        }

        sc.close();
    }
}