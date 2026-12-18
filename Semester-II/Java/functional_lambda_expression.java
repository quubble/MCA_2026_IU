interface Message {
    void show();
}

public class Main {
    public static void main(String[] args) {

        // Lambda Expression
        Message obj = () -> {
            System.out.println("Hello Java");
        };

        obj.show();
    }
}
