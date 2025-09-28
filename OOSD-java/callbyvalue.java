class callbyvalue {
    void changeValue(int x) {
        x = 50;
    }

    public static void main(String[] args) {
        int a = 10;
        callbyvalue obj = new callbyvalue();
        obj.changeValue(a);
        System.out.println(a);  // a ki value change nahi hogi
    }
}
