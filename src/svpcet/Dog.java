package svpcet;

public class Dog {
    static void show() {
        System.out.println("Hello");
    }
    static void show(int a, int b) {
        System.out.println("Hi");
    }
    static void show(int d, float c) {
        System.out.println("Bye");
    }
    public static void main(String[] args) {
        show();
        show(10, 20);
        show(10, 20f);
    }
}