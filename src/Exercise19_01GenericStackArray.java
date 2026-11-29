import java.util.Scanner;
public class Exercise19_01GenericStackArray {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        GenericStack<String> stack = new GenericStack<>();

        System.out.println("Enter five words:");
        for (int i = 0; i < 5; i++) {
            stack.push(input.nextLine());
        }

        System.out.println("Popped off the stack:");
        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }
    }
}

class GenericStack<E> {
    private E[] elements;
    private int size = 0;

    public GenericStack(){
       // elements = new E[2];      ***THIS IS WRONG IT BREAKS THE RULES!!!!
        elements = (E[]) new Object[2];
    }

    public void push (E item) {
        if (size == elements.length){
            E[] bigger = (E[]) new Object[elements.length * 2];
            for (int i = 0; i < elements.length; i++) {
                bigger[i] = elements[i];

            }
            elements = bigger;
        }
        elements[size] = item;
        size++;
    }

    public E pop(){
        size--;
        E item = elements[size];
        return item;
    }

    public E peek() {
        return elements[size - 1];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int getSize() {
        return size;
    }

}














