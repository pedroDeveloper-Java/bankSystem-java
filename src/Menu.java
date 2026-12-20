import java.util.InputMismatchException;
import java.util.Scanner;
import  static java.lang.System.out;
import java.math.BigDecimal;

public class Menu {
    public void run() {
        Scanner sc = new Scanner(System.in);
        boolean running = true;
        Choosing choosing = new Choosing();

        try {
            out.print("Create your ID: ");
            int id = sc.nextInt();
            choosing.setId(id);

            out.print("How much do you have initially? US$");
            BigDecimal initialMoney = sc.nextBigDecimal();
            choosing.setMoney(initialMoney);
        } catch (InputMismatchException e) {
            out.println("Enter only valid numbers. Restart the program using numbers.");
            return;
        }

        do {
            try {
                out.println("1. Pay someone");
                out.println("2. Get paid");
                out.println("3. Check your account");
                out.println("4. Last payments/receivements");
                out.println("5. Exit");
                out.print("Choose an option: ");
                int choose = sc.nextInt();


                if (choose == 5) {
                    out.print("Leaving...");
                    running = false;
                } else {
                    choosing.executing(sc,choose);
                }
            } catch (java.util.InputMismatchException e) {
                out.println("Enter an integer number.");
                sc.nextLine();
            }
        } while (running);
    }
}
