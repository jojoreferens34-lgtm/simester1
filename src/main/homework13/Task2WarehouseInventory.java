
package simester1.practice13.homework;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

class Product {
    private String sku;
    private String name;
    private double price;

    public Product(String sku, String name, double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Некоректна ціна");
        }

        this.sku = sku;
        this.name = name;
        this.price = price;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String toString() {
        return name + " " + price;
    }
}

class Warehouse {
    private HashMap<String, Product> catalog = new HashMap<>();
    private HashMap<String, Integer> stock = new HashMap<>();

    public boolean addProduct(Product p, int initialQty) {
        if (p == null || initialQty < 0 || catalog.containsKey(p.getSku())) {
            return false;
        }

        catalog.put(p.getSku(), p);
        stock.put(p.getSku(), initialQty);

        return true;
    }

    public boolean restock(String sku, int amount) {
        if (catalog.containsKey(sku) && amount > 0) {
            stock.put(sku, stock.getOrDefault(sku, 0) + amount);
            return true;
        }

        return false;
    }

    public boolean sell(String sku, int qty) {
        int count = stock.getOrDefault(sku, 0);

        if (qty > 0 && count >= qty) {
            stock.put(sku, count - qty);
            return true;
        }

        return false;
    }

    public int removeOutOfStock() {
        int count = 0;
        Iterator<Map.Entry<String, Integer>> it = stock.entrySet().iterator();

        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();

            if (entry.getValue() == 0) {
                catalog.remove(entry.getKey());
                it.remove();
                count++;
            }
        }

        return count;
    }

    public double getTotalInventoryValue() {
        double sum = 0;

        for (Map.Entry<String, Integer> entry : stock.entrySet()) {
            Product p = catalog.get(entry.getKey());
            sum += p.getPrice() * entry.getValue();
        }

        return sum;
    }

    public HashMap<String, Integer> getStockCopy() {
        return new HashMap<>(stock);
    }
}

public class Task2WarehouseInventory {
    public static void main(String[] args) {
        Warehouse warehouse = new Warehouse();

        warehouse.addProduct(new Product("SKU-1", "Ноутбук Lenovo", 28000), 3);
        warehouse.addProduct(new Product("SKU-2", "Мишка Logitech", 1200), 5);
        warehouse.addProduct(new Product("SKU-3", "Клавіатура Keychron", 3500), 2);
        warehouse.addProduct(new Product("SKU-4", "Кабель USB-C", 250), 4);

        System.out.println("Початкова вартість: " + warehouse.getTotalInventoryValue());

        warehouse.restock("SKU-2", 3);
        warehouse.sell("SKU-1", 1);
        warehouse.sell("SKU-3", 2);

        System.out.println("Продаж 10 кабелів: " + warehouse.sell("SKU-4", 10));

        warehouse.sell("SKU-4", 4);

        System.out.println("Видалено товарів: " + warehouse.removeOutOfStock());
        System.out.println("Залишки: " + warehouse.getStockCopy());
        System.out.println("Кінцева вартість: " + warehouse.getTotalInventoryValue());
    }
}
