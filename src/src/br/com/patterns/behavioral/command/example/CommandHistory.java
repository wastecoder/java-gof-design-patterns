package src.br.com.patterns.behavioral.command.example;

import java.util.Stack;

public class CommandHistory {

    private Stack<Command> history = new Stack<>();


    public void push(Command c) {
        history.push(c);
    }

    public Command pop() {
        if (!history.isEmpty()) {
            return history.pop();
        }
        return null;
    }
}
