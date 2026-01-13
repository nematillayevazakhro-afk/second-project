import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Student Manager ===");

        System.out.print("Ismni kiriting: ");
        String name = sc.nextLine();

        System.out.print("Yoshni kiriting: ");
        int age = sc.nextInt();

        System.out.print("Baho (0-100): ");
        int grade = sc.nextInt();

        System.out.println("\n--- Natija ---");
        System.out.println("Ism: " + name);
        System.out.println("Yosh: " + age);
        System.out.println("Baho: " + grade);

        if (grade >= 60) {
            System.out.println("Holat: O‘TDI ?");
        } else {
            System.out.println("Holat: YIQILDI ?");
        }

        sc.close();
    }
}
