import java.util.ArrayList;
import java.util.List;

class Account {
    private String accountNumber;
    private double balance;

    Account(String accountNumber, double balance){
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int deposit(double balance) {
        this.balance = balance;
        return 1;
    }

    public int withdraw(double amt){
        if (balance < amt) return -1;
        balance -= amt;
        return 1;
    }
}

class Bank {
    private static List<Account> accounts = new ArrayList<>();

    public static List<Account> getAccounts() {
        return accounts;
    }

    public static void setAccounts(List<Account> accounts) {
        Bank.accounts = accounts;
    }

    public static boolean addAccount(Account acc){
        return accounts.add(acc);
    }

    public static boolean removeAccount(Account acc){
        return accounts.remove(acc);
    }
}

class Book {

    private String title;
    private String author;
    private int year;
    public static List<Book> books = new ArrayList<>();
    
    public Book(String author, String title, int year) {
        this.author = author;
        this.title = title;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public static boolean addBook(Book book){
        return books.add(book);
    }

    public static boolean removeBook(Book book){
        return books.remove(book);
    }
}

public class ObjectDemo {
    public static void main(String[] args) {
        System.out.println("Hello world");
    }
}