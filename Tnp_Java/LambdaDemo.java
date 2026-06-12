@FunctionalInterface
interface Hello {
    String hello();
    // String Hii();

    static void sayBye() {
        System.out.println("Good Bye");
    }

    static void greating() {
        System.out.println("Happy holiday");
    }

}

@FunctionalInterface
interface Greating {

    void great(String name);

}

public class LambdaDemo {
    public static void main(String[] args) {
        Hello h = () -> "Hello World";
        System.out.println(h.hello());
        Hello.sayBye();
        Hello.greating();

        Greating g = (name) -> System.out.println("Hello " + name);
        g.great("chandan");

    }

}
