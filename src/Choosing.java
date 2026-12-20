import java.math.BigDecimal;
import java.util.Scanner;
import  static java.lang.System.out;
import java.util.ArrayList;


public class Choosing {
    private ArrayList<BigDecimal> payments = new ArrayList<>();
    private BigDecimal money = BigDecimal.ZERO;
    private int id;

    public void setId (int id){
        this.id = id;
    }
    public void setMoney (BigDecimal money) {
        this.money = money;
    }

    public void executing (Scanner sc, int choose) {
        switch (choose) {
            case 1 -> {
                if (confirmId(sc)) {
                    out.print("Enter the amount of money: US$");
                    BigDecimal moneyPayment = sc.nextBigDecimal();

                    if (moneyPayment.compareTo(money) <= 0 && moneyPayment.compareTo(BigDecimal.ZERO) > 0) {
                        money = money.subtract(moneyPayment);
                        payments.add(moneyPayment.negate());
                        out.println("Your payment has been approved.");
                    } else {
                        out.println("Invalid amount or insufficient funds.");
                    }
                }
            }
            case 2 -> {
                if (confirmId(sc)) {
                    out.print("Enter the amount of money: ");
                    BigDecimal moneyReceivement = sc.nextBigDecimal();

                    if (moneyReceivement.compareTo(BigDecimal.ZERO) <= 0) {
                        out.println("You must enter a value greater than zero.");
                    } else {
                        money = money.add(moneyReceivement);
                        payments.add(moneyReceivement);
                        out.println("Your receivement has been approved.");
                    }
                }
            }
            case 3 -> {
                out.println("ID: " + id);
                out.printf("Current balance: US$%.2f%n", money);
            }
            case 4 -> {
                if (payments.isEmpty()) {
                    out.println("No transactions yet.");
                } else {
                    for (BigDecimal transaction : payments) {
                        if (transaction.compareTo(BigDecimal.ZERO) < 0) {
                            out.printf("You've paid US$%.2f%n", transaction.abs());
                        } else {
                            out.printf("You've received US$%.2f%n", transaction);
                        }
                    }
                }
            }
            default -> out.println("Invalid option. Choose between 1 and 5.");
        }
    }
    private boolean confirmId (Scanner sc) {
        out.print("Confirm your ID: ");
        int idConfirmation = sc.nextInt();
        if (idConfirmation == id) {
            return true;
        } else {
            out.println("Incorrect ID. Action canceled.");
            return false;
        }
    }
}

