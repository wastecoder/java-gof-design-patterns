package src.br.com.patterns.structural.facade;

import src.br.com.patterns.structural.facade.example.GameEngineFacade;

/**
 * Facade para simplificar a inicialização do motor de jogo.
 * <p>
 * Internamente, coordena múltiplos sistemas do jogo como cenário, jogador,
 * som e interface (HUD), oferecendo uma interface única e simples para
 * iniciar o jogo.
 * </p>
 * <p>
 * Exemplo de uso real:
 * <ul>
 *     <li>
 *         Sistema de geração de relatórios:
 *         <ul>
 *             <li>Coleta de dados</li>
 *             <li>Formatação de layout</li>
 *             <li>Exportação em PDF ou Excel</li>
 *             <li>Envio por e-mail</li>
 *         </ul>
 *     </li>
 *     <li>
 *         Sistema de autenticação (ex: {@code login(email, senha)}):
 *         <ul>
 *             <li>Validar campos</li>
 *             <li>Consultar banco</li>
 *             <li>Verificar senha com hash</li>
 *             <li>Gerar token</li>
 *         </ul>
 *     </li>
 *     <li>
 *         Operações bancárias (ex: {@code pagamentoService.realizarPagamento()}):
 *         <ul>
 *             <li>Validar saldo</li>
 *             <li>Checar limite</li>
 *             <li>Gerar comprovante</li>
 *             <li>Registrar no histórico</li>
 *             <li>Notificar usuário</li>
 *         </ul>
 *     </li>
 * </ul>
 * </p>
 */

public class FacadeTest {

    public static void main(String[] args) {

        GameEngineFacade game = new GameEngineFacade();
        game.startGame();

        System.out.println("\nAfter some time playing...");
        game.saveProgress();

    }
}
