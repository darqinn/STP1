import java.util.ArrayList;
import java.util.List;

public class VarDemo {
    // var field = 10; // Не компилируется — var нельзя использовать для полей класса

    public static void main(String[] args) {
        // 1. int
        var num = 42;
        System.out.println(num + " -> " + ((Object) num).getClass().getSimpleName());

        // 2. String
        var text = "Java";
        System.out.println(text + " -> " + text.getClass().getSimpleName());

        // 3. ArrayList
        var list = new ArrayList<>(List.of("один", "два"));
        System.out.println(list + " -> " + list.getClass().getSimpleName());

        // 4. массив
        var arr = new int[]{1, 2, 3};
        System.out.println(java.util.Arrays.toString(arr) + " -> " + arr.getClass().getSimpleName());

        // 5. свой объект
        var account = new BankAccount("Тест", 100);
        System.out.println(account.getClass().getSimpleName() + " -> " + account.getClass().getSimpleName());

        // === Примеры, где var НЕ компилируется ===

        // 1. var без инициализации:
        // var x; // Ошибка: нельзя вывести тип без начального значения

        // 2. var как параметр метода:
        // public static void foo(var x) {} // Ошибка: var нельзя в параметрах метода

        // 3. var как поле класса:
        // (см. выше) var field = 10; // Ошибка: var только для локальных переменных

        // 4. var с null:
        // var n = null; // Ошибка: нельзя вывести тип из null
    }
}
