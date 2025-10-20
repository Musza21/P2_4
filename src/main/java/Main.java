import java.util.Scanner;
import java.lang.Math;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double a = 0, b = 0, c = 0;

        System.out.println("Wybierz działanie, posługując się odpowiednią liczbą:");
        System.out.println("Potęgowanie.1");
        System.out.println("a/b * c.2");
        System.out.println("Pole prostokąta.3");
        System.out.println("Pole trójkąta (wzór Herona).4");

        int wybor = scanner.nextInt();

        switch (wybor) {
            case 1:
                System.out.println("Potęgowanie. Podaj podstawę potęgi:");
                a = scanner.nextDouble();
                System.out.println("Podaj wykładnik potęgi:");
                b = scanner.nextDouble();
                System.out.println("Wynik to: " + Math.pow(a, b));
                break;

            case 2:    
                System.out.println("Obliczanie a/b * c. Podaj a:");
                a = scanner.nextDouble();
                System.out.println("Podaj b (nie może być zerem):");
                b = scanner.nextDouble();
                System.out.println("Podaj c:");
                c = scanner.nextDouble();

                if (b != 0) {
                    System.out.println("Wynik to: " + (a / b) * c);
                } else {
                    System.out.println("Błąd: Dzielenie przez zero!");
                }
                break;

            case 3:
                System.out.println("Pole prostokąta. Podaj długość boku a:");
                a = scanner.nextDouble();
                System.out.println("Podaj długość boku b:");
                b = scanner.nextDouble();
                System.out.println("Pole prostokąta to: " + a * b);
                break;

            case 4:
                System.out.println("Pole trójkąta (wzór Herona). Podaj długość boku a:");
                a = scanner.nextDouble();
                System.out.println("Podaj długość boku b:");
                b = scanner.nextDouble();
                System.out.println("Podaj długość boku c:");
                c = scanner.nextDouble();

                double p = (a + b + c) / 2.0;
                if (a + b > c && a + c > b && b + c > a) {
                    double pole = Math.sqrt(p * (p - a) * (p - b) * (p - c));
                    System.out.println("Połowa obwodu (p): " + p);
                    System.out.println("Pole trójkąta to: " + pole);
                } else {
                    System.out.println("Błąd: Z podanych boków nie można utworzyć trójkąta (warunek trójkąta nie jest spełniony).");
                }
                break;

            default:
                System.out.println("Wybrano nieznane działanie. Spróbuj ponownie.");
        }

        scanner.close();
    }
}