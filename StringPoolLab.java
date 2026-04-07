public class StringPoolLab {
    public static void main(String[] args) {
        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = new String("Hello");
        String s4 = new String("Hello");
        String s5 = s3.intern();
        String s6 = "Hel" + "lo";
        String half = "Hel";
        String s7 = half + "lo";

        // s1 и s2: оба литерала из пула -> == true
        System.out.println("s1 == s2: " + (s1 == s2));         // true
        System.out.println("s1.equals(s2): " + s1.equals(s2)); // true

        // s1 и s3: s3 через new — отдельный объект в куче -> == false
        System.out.println("s1 == s3: " + (s1 == s3));         // false
        System.out.println("s1.equals(s3): " + s1.equals(s3)); // true

        // s3 и s4: оба через new — два разных объекта -> == false
        System.out.println("s3 == s4: " + (s3 == s4));         // false
        System.out.println("s3.equals(s4): " + s3.equals(s4)); // true

        // s1 и s5: intern() возвращает ссылку из пула -> == true
        System.out.println("s1 == s5: " + (s1 == s5));         // true
        System.out.println("s1.equals(s5): " + s1.equals(s5)); // true

        // s1 и s6: конкатенация литералов вычисляется на этапе компиляции -> == true
        System.out.println("s1 == s6: " + (s1 == s6));         // true
        System.out.println("s1.equals(s6): " + s1.equals(s6)); // true

        // s1 и s7: конкатенация с переменной — создаётся новый объект -> == false
        System.out.println("s1 == s7: " + (s1 == s7));         // false
        System.out.println("s1.equals(s7): " + s1.equals(s7)); // true

        // StringBuilder
        StringBuilder sb = new StringBuilder();
        sb.append('H').append('e').append('l').append('l').append('o');
        String s8 = sb.toString();
        System.out.println("\nStringBuilder result:");
        System.out.println("s1 == s8: " + (s1 == s8));         // false
        System.out.println("s1.equals(s8): " + s1.equals(s8)); // true
    }
}
