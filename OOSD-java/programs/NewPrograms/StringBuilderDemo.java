public class StringBuilderDemo {
    public static void main(String[] args) {
        // Constructor examples
        StringBuilder sb1 = new StringBuilder(); // Empty
        StringBuilder sb2 = new StringBuilder(50); // With initial capacity
        StringBuilder sb = new StringBuilder("Java Programming");
        System.out.println("Initial StringBuilder: " + sb);

        // append()
        sb.append(" is awesome!");
        System.out.println("After append: " + sb);

        // delete()
        sb.delete(8, 14); // Deletes characters from index 8 to 13
        System.out.println("After delete: " + sb);

        // charAt()
        char ch = sb.charAt(5);
        System.out.println("Character at index 5: " + ch);

        // deleteCharAt()
        sb.deleteCharAt(5);
        System.out.println("After deleteCharAt: " + sb);

        // indexOf()
        int index = sb.indexOf("Java");
        System.out.println("Index of 'Java': " + index);

        // insert()
        sb.insert(13, " Fun");
        System.out.println("After insert: " + sb);

        // setCharAt()
        sb.setCharAt(5, 'X');
        System.out.println("After setCharAt: " + sb);

        // length()
        int len = sb.length();
        System.out.println("Current length: " + len);

        // replace()
        sb.replace(0, 5, "Welcome to");
        System.out.println("After replace: " + sb);

        // reverse()
        sb.reverse();
        System.out.println("After reverse: " + sb);

        // substring()
        String sub = sb.substring(5, 10); // This returns a String, not modifies sb
        System.out.println("Substring (5 to 10): " + sub);

        // toString()
        String finalStr = sb.toString();
        System.out.println("Final String: " + finalStr);
    }
}
