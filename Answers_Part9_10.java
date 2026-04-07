/*
 * =============================================
 * Часть 9: Эксперименты в jshell
 * =============================================
 *
 * Задание 9.1: Sealed-классы
 * > sealed interface Shape permits Circle, Square {}
 * > record Circle(double r) implements Shape {}
 * > record Square(double side) implements Shape {}
 * > Shape s = new Circle(5)
 * > s instanceof Circle c ? "Круг r=" + c.r() : "Не круг"
 * Результат: "Круг r=5.0"
 *
 * Вопрос: Что произойдёт при попытке создать record Triangle(double a) implements Shape {} ?
 * Ответ: Ошибка компиляции! Triangle не указан в permits списке sealed-интерфейса Shape.
 * Sealed-класс/интерфейс разрешает наследование только для явно перечисленных классов.
 *
 *
 * Задание 9.2: Цепочка лямбд
 * > Function<String,String> trim = String::trim
 * > Function<String,String> upper = String::toUpperCase
 * > Function<String,String> exclaim = s -> s + "!"
 * > var pipeline1 = trim.andThen(upper).andThen(exclaim)
 * > var pipeline2 = exclaim.compose(upper).compose(trim)
 * > pipeline1.apply(" hello world ") => "HELLO WORLD!"
 * > pipeline2.apply(" hello world ") => "HELLO WORLD!"
 *
 * Вопрос: Дают ли andThen() и compose() одинаковый результат?
 * Ответ: В данном случае — да, потому что порядок операций совпадает:
 *   pipeline1: trim -> upper -> exclaim
 *   pipeline2: compose читается справа налево: trim -> upper -> exclaim
 * Результаты будут различаться, если порядок функций в цепочке окажется разным,
 * например f.andThen(g) = g.compose(f), но f.andThen(g) != f.compose(g) если f != g.
 *
 *
 * Задание 9.3: EnumSet vs HashSet
 * > enum Color { RED, GREEN, BLUE, YELLOW, CYAN, MAGENTA, WHITE, BLACK }
 * > var enumSet = EnumSet.of(Color.RED, Color.GREEN, Color.BLUE)
 * > var hashSet = new HashSet<>(Set.of(Color.RED, Color.GREEN, Color.BLUE))
 * > enumSet.getClass().getSimpleName() => "RegularEnumSet"
 * > hashSet.getClass().getSimpleName() => "HashSet"
 *
 * Вопрос: Почему RegularEnumSet? Что при >64 константах?
 * Ответ: RegularEnumSet хранит элементы как биты в одном long (64 бита), что очень быстро.
 * Если в enum больше 64 констант, JDK использует JumboEnumSet, который хранит биты в массиве long[].
 *
 *
 * =============================================
 * Часть 10: Контрольные вопросы
 * =============================================
 *
 * 1. Что выведет код с Demo?
 *    static { "A " } -> { "B " } -> Demo() { "C " }
 *    main: "D " -> new Demo() -> "E " -> new Demo()
 *    Вывод: A D B C E B C
 *    Объяснение: статический блок выполняется один раз при загрузке класса (до main).
 *    Затем main печатает D. При каждом new Demo() сначала блок инициализации (B), потом конструктор (C).
 *
 *
 * 2. Доступ к членам Parent из Child (пакет b) и из другого класса в пакете b:
 *    - public члены: доступны и в Child, и в другом классе пакета b
 *    - protected члены: доступны в Child (через наследование), НЕ доступны в другом классе пакета b (другой пакет)
 *    - package-private: НЕ доступны ни в Child, ни в другом классе (разные пакеты)
 *    - private: НЕ доступны нигде кроме самого Parent
 *
 *
 * 3. Можно ли sealed-класс с record-наследниками?
 *    Да, можно. Преимущество: record неявно final, значит sealed-иерархия "закрыта".
 *    В switch с паттерн-матчингом компилятор знает все варианты и может проверить exhaustiveness
 *    (полноту покрытия) — не нужен default.
 *
 *
 * 4. String Pool и intern():
 *    String a = "Hello";          // из пула
 *    String b = new String("Hello"); // новый объект в куче
 *    String c = b.intern();       // возвращает ссылку из пула
 *    a == b  -> false (разные объекты)
 *    a == c  -> true  (intern вернул ту же ссылку из пула)
 *    b == c  -> false (b в куче, c из пула)
 *    String Pool — это специальная область памяти, где JVM хранит уникальные строковые литералы.
 *    intern() помещает строку в пул (если её там нет) и возвращает ссылку на пуловую версию.
 *
 *
 * 5. Конфликт default-методов:
 *    interface A { default void hello() { ... } }
 *    interface B { default void hello() { ... } }
 *    class C implements A, B { }
 *    Не компилируется, потому что C наследует hello() из обоих интерфейсов и компилятор
 *    не знает, какой выбрать. Исправление: переопределить hello() в C:
 *    class C implements A, B {
 *        @Override public void hello() { A.super.hello(); } // или B.super.hello() или своя реализация
 *    }
 *
 *
 * 6. StringBuilder vs StringBuffer:
 *    StringBuilder — не синхронизирован, быстрее, используется в однопоточном коде.
 *    StringBuffer — синхронизирован (потокобезопасный), медленнее.
 *    Сценарий для StringBuffer: несколько потоков одновременно дописывают в один и тот же буфер,
 *    например при сборе логов из нескольких потоков в общий StringBuffer.
 *
 *
 * 7. Код с лямбдой и переменной x:
 *    int x = 10;
 *    Runnable r = () -> System.out.println(x);
 *    r.run();
 *    Выведет: 10
 *    Если раскомментировать x = 20, код НЕ скомпилируется, т.к. переменная x используется
 *    в лямбде и должна быть effectively final (неизменяемой после инициализации).
 *
 *
 * 8. Лямбда, которую нельзя заменить на ссылку на метод:
 *    Пример: (a, b) -> a + b * 2
 *    Нельзя заменить, потому что это составное выражение с несколькими операциями.
 *    Ссылка на метод может указывать только на один конкретный существующий метод.
 *
 *
 * 9. EnumMap vs HashMap:
 *    EnumMap быстрее, потому что внутри это просто массив, индексируемый ordinal() значениями enum.
 *    Нет хеширования, нет коллизий — прямой доступ по индексу за O(1).
 *
 *
 * 10. record Point(int x, int y) {}:
 *    Компилятор автоматически генерирует: конструктор, геттеры x() и y(), equals(), hashCode(), toString().
 *    Нельзя добавить изменяемое (нефинальное) поле — все поля record неявно private final.
 *    Нельзя наследоваться от record — record неявно final и уже наследует java.lang.Record.
 */
