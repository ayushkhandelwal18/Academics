public class StringMethodsDemo {

    public static void main(String[] args) {

        String str = "  Hello Java World  ";
        String str2 = "hello java world";

        // 1. charAt()
        System.out.println("charAt(6): " + str.charAt(6)); // J

        // 2. equalsIgnoreCase()
        System.out.println("equalsIgnoreCase: " + str.trim().equalsIgnoreCase(str2)); // true

        // 3. indexOf()
        System.out.println("indexOf(\"Java\"): " + str.indexOf("Java")); // 7

        // 4. length()
        System.out.println("Length: " + str.length()); // includes spaces

        // 5. replace()
        String replaced = str.replace("Java", "Python");
        System.out.println("Replaced: " + replaced); // Hello Python World

        // 6. substring()
        System.out.println("substring(2, 7): " + str.substring(2, 7)); // Hello

        // 7. toLowerCase() and toUpperCase()
        System.out.println("toLowerCase: " + str.toLowerCase());
        System.out.println("toUpperCase: " + str.toUpperCase());

        // 8. trim()
        System.out.println("Trimmed: '" + str.trim() + "'"); // "Hello Java World"

        // 9. contains()
        System.out.println("Contains 'Java': " + str.contains("Java")); // true

        // 10. startsWith() and endsWith()
        System.out.println("Starts with '  He': " + str.startsWith("  He")); // true
        System.out.println("Ends with 'ld  ': " + str.endsWith("ld  ")); // true

        // 11. getChars()
        //void getChars(int srcBegin, int srcEnd, char[] dst, int dstBegin)
        // Parameter	Meaning
        // srcBegin	    Start index in the string (inclusive)
        // srcEnd	    End index in the string (exclusive)
        // dst	        Destination char array where characters will be copied
        // dstBegin	    Index in destination array from where to start storing
        char[] dst = new char[5];
        str.getChars(2, 7, dst, 0);
        System.out.print("getChars: ");
        System.out.println(dst); // Hello

        // 12. isEmpty()
        String empty = "";
        System.out.println("isEmpty: " + empty.isEmpty()); // true

        // 13. join()
        String joined = String.join("-", "One", "Two", "Three");
        System.out.println("join: " + joined); // One-Two-Three

        // 14. subSequence()
        CharSequence cs = str.subSequence(2, 7);
        System.out.println("subSequence(2,7): " + cs); // Hello

        // 15. valueOf()
        int num = 42;
        String valueStr = String.valueOf(num);
        System.out.println("valueOf(int): " + valueStr); // "42"

        // 16. concat()
        String greeting = "Hello";
        System.out.println("concat: " + greeting.concat(" World")); // Hello World
    }
}
