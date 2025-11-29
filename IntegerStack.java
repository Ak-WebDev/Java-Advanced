import java.util.*;
public class IntegerStack{
    private final Deque<Integer> stack = new ArrayDeque<>();

    // push element onto stack
    public void push(int value) {
        stack.push(value);
        System.out.println("Pushed: " + value);
    }

    // pop element from stack
    public int pop() {
        if (stack.isEmpty()) {
            throw new NoSuchElementException("Stack is empty. Cannot pop.");
        }
        int v = stack.pop();
        System.out.println("Popped: " + v);
        return v;
    }

    // check if empty
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    // demo
    public static void main(String[] args) {
        IntegerStack integerStack = new IntegerStack();
        System.out.println("Stack empty? " + integerStack.isEmpty());
        integerStack.push(10);
        integerStack.push(20);
        integerStack.push(30);
        System.out.println("Stack empty? " + integerStack.isEmpty());
        integerStack.pop();
        integerStack.pop();
        integerStack.pop();
        System.out.println("Stack empty? " + integerStack.isEmpty());
        try {
            integerStack.pop(); // will throw
        } catch (NoSuchElementException ex) {
            System.out.println("Caught exception: " + ex.getMessage());
        }
    }
}
