public class StringBufferDemo {
    public static void main(String[] args) {
        // 1. append()
        StringBuffer buffer1 = new StringBuffer("javaguides");
        buffer1.append(" - For Beginners");
        System.out.println("append(): " + buffer1);

        // 2. insert()
        StringBuffer buffer2 = new StringBuffer("javaguides");
        buffer2.insert(4, " - Java");
        System.out.println("insert(): " + buffer2);

        // 3. delete()
        StringBuffer buffer3 = new StringBuffer("javaguides");
        buffer3.delete(4, 8); // Deletes chars from index 4 to 7
        System.out.println("delete(): " + buffer3);

        // 4. reverse()
        StringBuffer buffer4 = new StringBuffer("javaguides");
        buffer4.reverse();
        System.out.println("reverse(): " + buffer4);

        // 5. replace()
        StringBuffer buffer5 = new StringBuffer("javaguides");
        buffer5.replace(0, 4, "JavaGuides"); // Replaces index 0 to 3
        System.out.println("replace(): " + buffer5);

        // 6. length()
        StringBuffer buffer6 = new StringBuffer("javaguides");
        int length = buffer6.length();
        System.out.println("length(): " + length);
    }
}
