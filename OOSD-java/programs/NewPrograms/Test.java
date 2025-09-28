//  public class Test {
//     public static void changeValue(int x) {
//         x = 100;
//     }

//     public static void main(String[] args) {
//         int a = 10;
//         changeValue(a);
//         System.out.println("Value of a after method call: " + a); // Output: 10
//     }
// } 

public class Test {
    public void changeValue(int x) {
        x = 100;
    }

    public static void main(String[] args) {
        int a = 10;

        // ✅ Object banaya
        Test obj = new Test();
        obj.changeValue(a);

        System.out.println("Value of a after method call: " + a); // Output: 10
    }
}



