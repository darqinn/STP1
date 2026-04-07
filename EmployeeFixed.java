/*
 * Задание 1.2: Модификаторы доступа — анализ и исправление
 *
 * Таблица:
 * Строка | Компилируется? | Почему?
 * A      | Да             | name — public, доступно отовсюду
 * B      | Нет            | age — protected, доступен только в подклассах и том же пакете, а HRSystem в другом пакете и не наследник
 * C      | Нет            | salary — package-private (без модификатора), доступен только в том же пакете
 * D      | Нет            | password — private, доступен только внутри Employee
 * E      | Да             | getRole() — public, доступен отовсюду
 * F      | Нет            | promote() — protected, HRSystem не наследник и в другом пакете
 * G      | Нет            | printSummary() — package-private, другой пакет
 * H      | Нет            | validatePassword() — private, доступен только внутри Employee
 */

public class EmployeeFixed {
    private String name;
    private int age;
    private double salary;
    private String password;

    public EmployeeFixed(String name, int age, double salary, String password) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getSalary() {
        return salary;
    }

    // геттера для password нет — намеренно

    public String getRole() {
        return "Employee";
    }

    public void promote(double raise) {
        this.salary += raise;
    }

    public void printSummary() {
        System.out.println(name + ", " + age + " лет, " + salary);
    }

    private boolean validatePassword(String input) {
        return password.equals(input);
    }

    public boolean authenticate(String input) {
        return validatePassword(input);
    }

    public static void main(String[] args) {
        EmployeeFixed emp = new EmployeeFixed("Иван", 30, 80000, "secret");
        System.out.println(emp.getName());
        System.out.println(emp.getAge());
        System.out.println(emp.getSalary());
        System.out.println(emp.getRole());
        emp.promote(5000);
        emp.printSummary();
        System.out.println("Аутентификация: " + emp.authenticate("secret"));
        System.out.println("Аутентификация: " + emp.authenticate("wrong"));
    }
}
