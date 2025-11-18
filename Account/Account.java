import java.util.Date;
import java.time.LocalDate;

public class Account {
    private int ID;
    private double balance;
    private double annualinterestrate;
    private Date datecreated;
    double days;
    double newamount;
    double newasdf;
    double newbalance;
    Date currentDate = new Date();
    LocalDate date = LocalDate.now();
    int year = date.getYear();
    int month = date.getMonthValue();
    int day = date.getDayOfMonth();

    Account() {
        ID = 0;
        balance =0;
        annualinterestrate = 0;
        datecreated = currentDate;
    }

    Account(int newID, double newbalance, double newintrest, double withdraw, double deposit, double newdate) {
        ID = newID;
        balance = newbalance;
        annualinterestrate = newintrest;
        newamount = withdraw;
        newasdf = deposit;
        days = newdate;
    }

    int ID() {
        return ID;
    }
    double getmonthlyintrestrate() {
        return (annualinterestrate / 100); 
    }
    double monthlyintrest() {
        return balance * (days * getmonthlyintrestrate());
    }
    double Withdraw() {
        return balance - newamount; 
    }
    double Deposit() {
        return balance + newasdf;
    }
    String datecreated() {
        return day + "/" + month + "/" + year;
    }
}