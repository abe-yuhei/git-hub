package gitkensyu;

import java.util.Scanner;

// 口座クラス
class Account {
    private int balance;

    public Account(int balance) {
        this.balance = balance;
    }

    public int getBalance() {
        return balance;
    }

    public void deposit(int amount) {
        balance += amount;
        System.out.println(amount + " 円入金しました");
    }

    public boolean withdraw(int amount) {
        if (amount > balance) {
            System.out.println("残高不足です");
            return false;
        }
        balance -= amount;
        System.out.println(amount + " 円出金しました");
        return true;
    }
}

// ATMクラス
class ATM {
    private Account account;
    private Scanner scanner = new Scanner(System.in);

    public ATM(Account account) {
        this.account = account;
    }

    public void start() {
        while (true) {
            System.out.println("\n--- ATMメニュー ---");
            System.out.println("1: 残高確認");
            System.out.println("2: 入金");
            System.out.println("3: 出金");
            System.out.println("4: 終了");
            System.out.print("選択 > ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    showBalance();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    System.out.println("終了します");
                    return;
                default:
                    System.out.println("不正な入力です");
            }
        }
    }

    private void showBalance() {
        System.out.println("残高: " + account.getBalance() + " 円");
    }

    private void deposit() {
        System.out.print("入金額 > ");
        int amount = scanner.nextInt();
        account.deposit(amount);
    }

    private void withdraw() {
        System.out.print("出金額 > ");
        int amount = scanner.nextInt();
        account.withdraw(amount);
    }
}

// メインクラス
public class ATMApp {
    public static void main(String[] args) {

        // 初期残高 10000円
        Account account = new Account(10000);

        ATM atm = new ATM(account);

        atm.start();
    }
}
