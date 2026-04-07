import java.util.*;
import java.util.stream.*;

record Order(String customer, String product, double price, int quantity) {
    double total() { return price * quantity; }
}

public class OrderAnalytics {
    public static void main(String[] args) {
        List<Order> orders = List.of(
            new Order("Алиса", "Ноутбук", 45000, 1),
            new Order("Борис", "Мышь", 1500, 2),
            new Order("Алиса", "Клавиатура", 3500, 1),
            new Order("Вера", "Монитор", 25000, 1),
            new Order("Глеб", "Наушники", 2000, 3),
            new Order("Борис", "Веб-камера", 4500, 1),
            new Order("Вера", "Кабель", 500, 5),
            new Order("Алиса", "SSD", 6000, 2),
            new Order("Глеб", "Коврик", 800, 1),
            new Order("Дима", "Принтер", 15000, 1),
            new Order("Дима", "Бумага", 600, 10)
        );

        // 1. Заказы дороже 5000
        System.out.println("=== Заказы дороже 5000 руб. ===");
        orders.stream()
              .filter(o -> o.total() > 5000)
              .forEach(o -> System.out.println(o.customer() + " - " + o.product() + ": " + o.total()));

        // 2. Уникальные имена клиентов, отсортированные
        System.out.println("\n=== Клиенты ===");
        List<String> customers = orders.stream()
            .map(Order::customer)
            .distinct()
            .sorted()
            .toList();
        customers.forEach(System.out::println);

        // 3. Общая выручка
        double totalRevenue = orders.stream()
            .mapToDouble(Order::total)
            .sum();
        System.out.printf("\nОбщая выручка: %.0f руб.%n", totalRevenue);

        // 4. Самый дорогой заказ
        orders.stream()
              .max(Comparator.comparingDouble(Order::total))
              .ifPresent(o -> System.out.println("Самый дорогой: " + o.customer() + " - " + o.product() + " (" + o.total() + ")"));

        // 5. Количество заказов в каждой категории (по product)
        System.out.println("\n=== Количество заказов по товарам ===");
        Map<String, Long> countByProduct = orders.stream()
            .collect(Collectors.groupingBy(Order::product, Collectors.counting()));
        countByProduct.forEach((k, v) -> System.out.println(k + ": " + v));

        // 6. Средняя стоимость заказа по клиенту
        System.out.println("\n=== Средняя стоимость по клиентам ===");
        Map<String, Double> avgByCustomer = orders.stream()
            .collect(Collectors.groupingBy(Order::customer, Collectors.averagingDouble(Order::total)));
        avgByCustomer.forEach((k, v) -> System.out.printf("%s: %.2f%n", k, v));

        // 7. Разделение на дорогие и дешёвые
        System.out.println("\n=== Дорогие (>3000) и дешёвые ===");
        Map<Boolean, List<Order>> partitioned = orders.stream()
            .collect(Collectors.partitioningBy(o -> o.total() > 3000));
        System.out.println("Дорогие:");
        partitioned.get(true).forEach(o -> System.out.println("  " + o.product() + ": " + o.total()));
        System.out.println("Дешёвые:");
        partitioned.get(false).forEach(o -> System.out.println("  " + o.product() + ": " + o.total()));

        // 8. Названия товаров дороже 1000, без дубликатов, в верхнем регистре
        System.out.println("\n=== Товары дороже 1000 (верхний регистр) ===");
        orders.stream()
              .filter(o -> o.price() > 1000)
              .map(Order::product)
              .distinct()
              .map(String::toUpperCase)
              .forEach(System.out::println);
    }
}
