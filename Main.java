import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("🎓 Öğrenci Not Sistemi\n");

        while (true) {
            System.out.print("Öğrenci adı (bitirmek için 'q'): ");
            String name = input.nextLine();

            if (name.equalsIgnoreCase("q")) break;

            System.out.print("1. not: ");
            double g1 = input.nextDouble();

            System.out.print("2. not: ");
            double g2 = input.nextDouble();
            input.nextLine(); // satır boşluğu temizle

            students.add(new Student(name, g1, g2));
        }

        System.out.println("\n📋 Tüm Öğrenciler:");
        for (Student s : students) {
            s.printInfo();
        }

        input.close();
    }
}
