class Outer {
    void outerMethod() {
        System.out.println(" Outer Method");

        class Inner {
            void innerMethod() {
                System.out.println("Inner Method");
            }
        }

        Inner obj = new Inner();
        obj.innerMethod();
    }
}

public class neste {
    public static void main(String[] args) {
        Outer obj = new Outer();
        obj.outerMethod();
    }
}
