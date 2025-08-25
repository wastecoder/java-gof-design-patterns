package src.br.com.patterns.behavioral.command.example;

public class CopyCommand extends Command {

    public CopyCommand(Application app, Editor editor) {
        super(app, editor);
    }


    @Override
    public boolean execute() {
        app.setClipboard(editor.getSelection());
        return false;
    }
}
