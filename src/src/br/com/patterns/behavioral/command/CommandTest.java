package src.br.com.patterns.behavioral.command;

import src.br.com.patterns.behavioral.command.example.Application;
import src.br.com.patterns.behavioral.command.example.CopyCommand;
import src.br.com.patterns.behavioral.command.example.CutCommand;
import src.br.com.patterns.behavioral.command.example.Editor;
import src.br.com.patterns.behavioral.command.example.PasteCommand;

/**
 * Teste para o padrão de projeto Command.
 * <p>
 * Esta é uma simulação de um editor de texto baseado em comandos.
 * </p>
 *
 * <p>
 * Utiliza comandos para encapsular operações como copiar, cortar, colar e desfazer,
 * permitindo que essas ações sejam executadas, registradas e desfeitas de forma independente da lógica da UI ou do editor.
 * </p>
 *
 * <p>
 * Arquivos envolvidos:
 *     <ul>
 *         <li><b>Command</b>: classe abstrata que define a estrutura de todos os comandos (execute, undo, backup).</li>
 *         <li><b>CopyCommand, CutCommand, PasteCommand, UndoCommand</b>: implementações concretas de ações específicas.</li>
 *         <li><b>Editor</b>: atua como receptor dos comandos (onde as operações acontecem).</li>
 *         <li><b>Application</b>: emissor que dispara os comandos e gerencia o clipboard e histórico.</li>
 *         <li><b>CommandHistory</b>: estrutura de pilha que armazena os comandos executados.</li>
 *     </ul>
 * </p>
 *
 * <p>
 * Exemplos de uso real:
 *     <ul>
 *         <li>Editores de texto com funcionalidade de desfazer/refazer</li>
 *         <li>Botões de UI mapeados para operações (Ctrl+C, Ctrl+V, Ctrl+Z)</li>
 *         <li>Sistemas de transações que precisam de capacidade de rollback</li>
 *         <li>Sistemas de processamento em lote com comandos em fila</li>
 *         <li>Engines de jogos com ações reversíveis de jogador</li>
 *     </ul>
 * </p>
 */

public class CommandTest {

    public static void main(String[] args) {

        Editor editor = new Editor();
        editor.setText("Hello, World!");
        editor.setSelection(7, 12); // seleciona "World"

        Application app = new Application(editor);

        app.executeCommand(new CopyCommand(app, editor));
        app.executeCommand(new CutCommand(app, editor));
        System.out.println("After cut: " + editor.getText()); // "Hello, !"

        app.executeCommand(new PasteCommand(app, editor));
        System.out.println("After paste: " + editor.getText()); // "Hello, World!"

        app.undo(); // undo paste
        System.out.println("After undo: " + editor.getText()); // "Hello, !"

        app.undo(); // undo cut
        System.out.println("After undo: " + editor.getText()); // "Hello, World!"

    }
}
