import java.util.HashMap;
import java.util.LinkedList;

public class Mod6LinkedList {
    public static void main(String[] args) {
        MyLinkedList<String> list = new MyLinkedList<>();

        // ADDING
        list.addFirst("Bananna");
        list.addFirst("Apple");
        list.addLast("Date");
        list.addLast("Elderberries");
        list.add(0, "Cookie");
        System.out.println("Test 1 - after adds: " + list + ", size " + list.getSize());

        // GETTING
        System.out.println("Test 2 - getFirst: " + list.getFirst() + ", getLast: " + list.getLast() + ", get(2): " + list.get(2));

        // REMOVING
        System.out.println("Test 3 - removeFirst: " + list.removeFirst());
        System.out.println("     removeLast: " + list.removeLast());
        System.out.println("     remove(1): " + list.remove(1));
        System.out.println("     left: " + list + ", size " + list.getSize());

        // Timing: HashMap vs MyLinkedList
        HashMap<Integer, Integer> hm = new HashMap<>();
        MyLinkedList<Integer> ll = new MyLinkedList<>();
        for (int i = 0; i < 100000; i++) {
            hm.put(i, i);
            ll.addLast(i);
        }

        long startHM = System.currentTimeMillis();
        for (int i = 0; i < 1000; i++) {
            hm.remove(50000 + i);
        }
        long elapsedHM = System.currentTimeMillis() - startHM;

        long startLL = System.currentTimeMillis();
        for (int i = 0; i < 1000; i++) {
            ll.remove(50000);
        }
        long elapsedLL = System.currentTimeMillis() - startLL;

        System.out.println("Time to remove 1000 from HashMap: " + elapsedHM + " ms");
        System.out.println("Time to remove 1000 from MyLinkedList: " + elapsedLL + " ms");
    }
}

class Node<E> {
    E value;
    Node<E> next;

    public Node(E value) {
        this.value = value; // Bug # 2 needed "this"
    }
}

class MyLinkedList<E> {
    private Node<E> head;
    private Node<E> tail;
    private int size;

    public MyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    public void addFirst(E value) {
        Node<E> newNode = new Node<>(value);
        newNode.next = head;

        head = newNode;
        size++;
        if (tail == null){  //painful error fixed here without this tail still null
            tail = head;
        }
    }

    public void addLast(E value) {
        Node<E> newNode = new Node<>(value);
        if (size == 0) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public void add(Integer index, E value) {
        if (index == 0) {
            addFirst(value);
        } else if (index >= size) {
            addLast(value);
        } else {
            Node<E> current = head;
            for (int i = 1; i < index; i++) {
                current = current.next;
            }
            Node<E> newNode = new Node<>(value);
            newNode.next = current.next;
            current.next = newNode;
            size++;
        }
    }

    public E getFirst() {
        if (size == 0) {
            return null;
        }
        return head.value;
    }

    public E getLast() {
        if (size == 0) {
            return null;
        }
        return tail.value;
    }

    public E get(Integer guard) {
        if (guard < 0 || guard >= size) {
            return null;
        }
        Node<E> current = head;
        for (int i = 0; i < guard; i++) {
            current = current.next;
        }
        return current.value;
    }

    public E removeFirst() {
        if (size == 0) {
            return null;
        }
        Node<E> temp = head;
        head = head.next;
        size--;
        if (head == null) {
            tail = null;
        }
        return temp.value;
    }

    public E removeLast() {
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            Node<E> temp = head;
            head = null;
            tail = null;
            size = 0;
            return temp.value;
        }
        Node<E> current = head;
        for (int i = 0; i < size - 2; i++) {
            current = current.next;
        }
        Node<E> temp = tail;
        tail = current;
        tail.next = null;
        size--;
        return temp.value;
    }

    public E remove(Integer index) {
        if (index < 0 || index >= size) {
            return null;
        }
        if (index == 0) {
            return removeFirst();
        }
        if (index == size - 1) {
            return removeLast();
        }
        Node<E> previous = head;
        for (int i = 1; i < index; i++) {
            previous = previous.next;
        }
        Node<E> current = previous.next;
        previous.next = current.next;
        size--;
        return current.value;
    }

    public int getSize() {
        return size;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");
        Node<E> current = head;
        while (current != null) {
            result.append(current.value);
            if (current.next != null) {
                result.append(", ");
            }
            current = current.next;
        }
        return result.append("]").toString();
    }
}


















