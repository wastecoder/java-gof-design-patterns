package src.br.com.patterns.behavioral.command.example;

public class Application {

    private String clipboard;
    private Editor activeEditor;
    private CommandHistory history = new CommandHistory();


    public Application(Editor editor) {
        this.activeEditor = editor;
    }

    public void executeCommand(Command command) {
        if (command.execute()) {
            history.push(command);
        }
    }

    public void undo() {
        Command command = history.pop();
        if (command != null) {
            command.undo();
        }
    }

    public String getClipboard() {
        return clipboard;
    }

    public void setClipboard(String clipboard) {
        this.clipboard = clipboard;
    }

    public Editor getEditor() {
        return activeEditor;
    }
}
