
package CafeteriaSystem;

public class undoStack {
    
    private UndoAction[] stack;
    private int top;

    public undoStack() {
        stack = new UndoAction[100];
        top = -1;
    }

    public boolean isEmpty() { return top == -1; }

    public boolean isFull() { return top == stack.length - 1; }

    public boolean push(UndoAction action) {
        if (isFull()) {                       // discard the oldest action
            for (int i = 0; i < top; i++) {
                stack[i] = stack[i + 1];
            }
            stack[top] = action;
            return true;
        }
        top++;
        stack[top] = action;
        return true;
    }

    public UndoAction pop() {
        if (isEmpty()) return null;
        UndoAction action = stack[top];
        stack[top] = null;
        top--;
        return action;
    }

    public UndoAction peek() {
        return isEmpty() ? null : stack[top];
    }
}
