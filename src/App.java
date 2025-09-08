
import java.util.Random;
import java.util.Scanner;

public class App {
    public static double plus(int a, int b) {
        return (double) a + b;
    }

    public static double minus(int a, int b) {
        return (double) a - b;
    }

    public static double multiplikation(int a, int b) {
        return (double) a * b;
    }

    public static double division(int a, int b) {
        return (double) a / b;
    }

    public static void main(String[] args) throws Exception {
        Scanner tb = new Scanner(System.in);

        boolean end = true;
        int val;

        while (end == true) {
            System.out.println("Menu:");
            System.out.println("1.Additon");
            System.out.println("2.Subtratkion");
            System.out.println("3.Multiplikation");
            System.out.println("4.Division");
            System.out.println("5. Avsluta");
            System.out.println("Ange val:");
            val = tb.nextInt();
            if (val == 5) {
                end = false;
                break;
            } else if (val > 5 || val < 1) {
                System.out.println("Fel val, Välj mellan 1-5");
                System.out.println("Tryck på någon knapp för att fortsätta");

                tb.nextLine();
                tb.nextLine();
                continue;
            }

            int a;
            while (true) {
                System.out.println("Ange tal 1:");
                try {
                    a = tb.nextInt();
                } catch (Exception e) {
                    System.out.println("Använd siffror");
                    tb.nextLine();
                    continue;
                }
                break;
            }
            int b;
            while (true) {
                System.out.println("Ange tal 2:");
                try {
                    b = tb.nextInt();
                } catch (Exception e) {
                    System.out.println("Använd siffror");
                    tb.nextLine();
                    continue;
                }
                break;
            }

            double resultat = 0;

            switch (val) {
                case 1:
                    resultat = plus(a, b);
                    break;
                case 2:
                    resultat = minus(a, b);
                    break;
                case 3:
                    resultat = multiplikation(a, b);
                    break;
                case 4:
                    resultat = division(a, b);
                    break;
            }

            System.out.println("resultat:" + resultat);

            tb.nextLine();
            tb.nextLine();

        }
        tb.close();

    }
}
