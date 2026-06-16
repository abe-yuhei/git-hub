package gitkensyu;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// 商品クラス
class Product {
    private String name;
    private int price;
    private int stock;

    public Product(String name, int price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String getName() { return name; }
    public int getPrice() { return price; }
    public int getStock() { return stock; }

    public void reduceStock() {
        stock--;
    }

    public boolean isAvailable() {
        return stock > 0;
    }
}

// 自販機クラス
class VendingMachine {
    private List<Product> products = new ArrayList<>();
    private int balance = 0;
    private int sales = 0;

    private final int LIMIT = 1990;

    public VendingMachine() {
        // 商品（条件満たす）
        products.add(new Product("コーラ", 110, 5));
        products.add(new Product("水", 120, 5));
        products.add(new Product("お茶", 130, 5));
        products.add(new Product("コーヒー", 150, 5));
        products.add(new Product("ジュース", 200, 5));
    }

    public void insertMoney(int money) {
        if (!(money == 10 || money == 50 || money == 100 || money == 500 || money == 1000)) {
            System.out.println("使用できないお金です");
            return;
        }

        if (balance + money > LIMIT) {
            System.out.println("投入上限を超えています");
            return;
        }

        balance += money;
        System.out.println("現在の投入金額: " + balance + "円");
    }

    public void showProducts() {
        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);

            if (p.isAvailable()) {
                System.out.println(i + ": " + p.getName() + " " + p.getPrice() + "円（在庫:" + p.getStock() + "）");
            } else {
                System.out.println(i + ": " + p.getName() + " 売り切れ");
            }
        }
    }

    public void buyProduct(int index) {
        if (index < 0 || index >= products.size()) {
            System.out.println("存在しない商品です");
            return;
        }

        Product p = products.get(index);

        if (!p.isAvailable()) {
            System.out.println("売り切れです");
            return;
        }

        if (balance < p.getPrice()) {
            System.out.println("お金が足りません");
            return;
        }

        balance -= p.getPrice();
        sales += p.getPrice();
        p.reduceStock();

        System.out.println(p.getName() + " を購入しました");
    }

    public void returnChange() {
        System.out.println("おつり: " + balance + "円");
        balance = 0;
    }

    public void showSales() {
        System.out.println("売上: " + sales + "円");
    }
}

// メイン
public class VendingMachineApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        VendingMachine vm = new VendingMachine();

        while (true) {
            System.out.println("\n1: お金投入  2: 商品表示  3: 購入  4: おつり  5: 売上  0: 終了");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("金額 > ");
                    vm.insertMoney(sc.nextInt());
                    break;

                case 2:
                    vm.showProducts();
                    break;

                case 3:
                    System.out.print("商品番号 > ");
                    vm.buyProduct(sc.nextInt());
                    break;

                case 4:
                    vm.returnChange();
                    break;

                case 5:
                    vm.showSales();
                    break;

                case 0:
                    System.out.println("終了");
                    return;

                default:
                    System.out.println("不正な入力");
            }
        }
    }
}