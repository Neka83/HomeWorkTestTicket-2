package ticket2;

import java.util.LinkedList;

/**
 * Билет №2
 * 1. OutOfMemoryError — ошибка при нехватке памяти JVM
 * 2. В конструкторе можно выбрасывать исключения
 * 3. LinkedList — двусвязный список
 */
public class Ticket2Demo {

    public static void main(String[] args) {

        // ===== LinkedList =====
        LinkedList<String> list = new LinkedList<>();
        list.add("A");
        list.add("B");
        list.addFirst("Start");
        list.addLast("End");

        System.out.println("First: " + list.getFirst());
        System.out.println("Last: " + list.getLast());
        System.out.println("By index: " + list.get(1));

        list.removeFirst();
        list.removeLast();

        // ===== Exception in constructor ======
        try {
            User user = new User(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception from constructor: " + e.getMessage());
        }

        // ===== OutOfMemoryError =====
        /*
         * OutOfMemoryError возникает при нехватке памяти JVM.
         * Это Error, а не Exception, и обычно не обрабатывается.
         */
    }
}

class User {

    private int age;

    public User(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        this.age = age;
    }
}