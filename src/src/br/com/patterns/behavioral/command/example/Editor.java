package src.br.com.patterns.behavioral.command.example;

public class Editor {

    private String text = "";
    private int selectionStart = 0;
    private int selectionEnd = 0;


    public String getText() {
        return text;
    }

    public void setText(String t) {
        this.text = t;
    }

    public void setSelection(int start, int end) {
        this.selectionStart = start;
        this.selectionEnd = end;
    }

    public String getSelection() {
        if (selectionStart >= 0 && selectionEnd <= text.length()) {
            return text.substring(selectionStart, selectionEnd);
        }
        return "";
    }

    public void deleteSelection() {
        if (selectionStart >= 0 && selectionEnd <= text.length()) {
            text = text.substring(0, selectionStart) + text.substring(selectionEnd);
        }
    }

    public void replaceSelection(String replacement) {
        deleteSelection();
        text = text.substring(0, selectionStart) + replacement + text.substring(selectionStart);
    }
}
