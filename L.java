import java.util.*;
interface A {
    int operation(int a, int b);
}

 class Main {
    public static void main(String[] args) {
        A obj = (a, b) -> a + b;
        System.out.println("Sum: " + obj.operation(5, 3)); // Output: Sum: 8
    }
}