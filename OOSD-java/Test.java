//nested class --->>> both are correct 

// class Outer {
//     class Inner {  // Inner Class
//         void show() {
//             System.out.println("Hello from Inner Class!");
//         }
//     }
// }

// public class Test {
//     public static void main(String[] args) {
//         Outer.Inner obj = new Outer().new Inner();
//         obj.show();
//     }
// }

public class Test {

    class Outer {
        class Inner {  // Inner Class
            void show() {
                System.out.println("Hello from Inner Class!");
            }
        }
    }

    public static void main(String[] args) {
        Test t = new Test();  // Pehle Test class ka object banao
        Outer.Inner obj = t.new Outer().new Inner();  // Ab Outer aur Inner ka object
        obj.show();
    }
}

// Agar Outer ko Test ke andar likh diya, toh ab Outer class Test ka non-static member ho gaya.
// 2️⃣ Non-static class ka object directly main() me nahi bana sakte, pehle Test class ka object banana padega.
// 3️⃣ Agar Outer ko static kar dete, toh main() me directly object bana sakte the.

// 🚀 Hope ab clear ho gaya! Koi aur doubt ho toh batao. 😃