import java.util.*;
import java.io.*;

class Inheritance {

    void parentMethod() {
        System.out.println("Hello Inheritance. I am parent\n");
    }
}

class Child extends Inheritance {

    void childMethod() {
        System.out.println("I am the child\n");
    }
}

public class Main {

    public static void main(String[] args) {

        Child obj = new Child();
        Inheritance p = new Inheritance();

        obj.parentMethod();
        obj.childMethod();

        p.parentMethod();
        
    }
}