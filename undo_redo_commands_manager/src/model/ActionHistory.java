package model;

import java.util.Stack;

public class ActionHistory {

    private final Stack<String> undoStack;
    private final Stack<String> redoStack;
    private String currentState;

    public ActionHistory(String initialState) {
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
        this.currentState = initialState;
        this.undoStack.push(initialState);
    }

    public void execute(String actionResult) {
        this.currentState = actionResult;
        this.undoStack.push(actionResult);
        this.redoStack.clear();
    }

    public String undo() {
        if (this.undoStack.size() > 1) {
            String undoneState = this.undoStack.pop();
            this.redoStack.push(undoneState);
            this.currentState = this.undoStack.peek();
        }
        return this.currentState;
    }

    public String redo() {
        if (!this.redoStack.isEmpty()) {
            String redoneState = this.redoStack.pop();
            this.undoStack.push(redoneState);
            this.currentState = redoneState;
        }
        return this.currentState;
    }

    public String getCurrentState() {
        return this.currentState;
    }

    public String getUndoStatus() {
        return this.undoStack.toString();
    }

    public String getRedoStatus() {
        return this.redoStack.toString();
    }
}